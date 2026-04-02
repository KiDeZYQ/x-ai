package com.rampage.concurrent;

import lombok.AllArgsConstructor;

import javax.sound.midi.MidiDevice;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class LockFreeVector<E> {

    private final AtomicReferenceArray<AtomicReferenceArray<E>> buckets;

    private final AtomicReference<Descriptor<E>> descriptor;

    private static final int FIRST_BUCKET_SIZE = 8;

    private static final int N_BUCKETS = 30;

    private static int zeroNumFirst = Integer.numberOfLeadingZeros(FIRST_BUCKET_SIZE);

    public LockFreeVector() {
        // 注意这里buckets为了不扩容，初始化30个数组，第一个数组长度为8 第二个数组长度为16 第三个为32 第n个为 8+2^(n-1)  。。。依次类推
        this.buckets = new AtomicReferenceArray<>(N_BUCKETS);
        buckets.set(0,new AtomicReferenceArray<>(FIRST_BUCKET_SIZE));
        this.descriptor = new AtomicReference<Descriptor<E>>(new Descriptor<E>(0, null));
    }

    public void pushBack(E e) {
        Descriptor<E> des;
        Descriptor<E> newD;
        do {
            des = descriptor.get();
            des.completeWrite();

            // 注意这里des.size存储的就是整个vector中的元素个数 所以这里还需要加上最开始的桶中的8个元素，后续用zeroNumFirst减去才能得到正确的桶的下标
            int pos = des.size + FIRST_BUCKET_SIZE;
            int zeroNumPos = Integer.numberOfLeadingZeros(pos);
            int bucketId = zeroNumFirst - zeroNumPos;
            // 如果对应的桶还未初始化，则进行初始化
            if (buckets.get(bucketId) == null) {
                int newLen = 2 * buckets.get(bucketId - 1).length();
                System.out.println("New length is:" + newLen);
                buckets.compareAndSet(bucketId, null, new AtomicReferenceArray<>(newLen));
            }

            // 求得该元素在当前bucket下的下标
            int idx = (0x80000000 >>> zeroNumPos) ^ pos;
            newD = new Descriptor<>(des.size + 1, new WriteDescriptor<>(buckets.get(bucketId), null, e, idx));

        } while (!descriptor.compareAndSet(des, newD));
        descriptor.get().completeWrite();
    }

    public E get(int index) {
        int pos = index + FIRST_BUCKET_SIZE;
        int zeroNumPos = Integer.numberOfLeadingZeros(pos);
        int bucketId = zeroNumFirst - zeroNumPos;
        int idx = (0x80000000 >>> zeroNumPos) ^ pos;
        return  buckets.get(bucketId).get(idx);
    }

    @AllArgsConstructor
    static class Descriptor<E> {
        public int size;

        volatile WriteDescriptor<E> write;

        public void completeWrite() {
            WriteDescriptor<E> temp = this.write;
            if (temp != null) {
                temp.doIt();
                write = null;
            }
        }
    }

    static class WriteDescriptor<E> {
        public E oldV;

        public E newV;

        public AtomicReferenceArray<E> addr;

        public int addrIdx;

        public WriteDescriptor(AtomicReferenceArray<E> addr, E oldV, E newV, int addrIdx) {
            this.addr = addr;
            this.oldV = oldV;
            this.newV = newV;
            this.addrIdx = addrIdx;
        }

        public void doIt() {
            addr.compareAndSet(addrIdx, oldV, newV);
        }
    }
}
