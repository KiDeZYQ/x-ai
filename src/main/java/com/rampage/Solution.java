package com.rampage;

import java.util.PriorityQueue;

public class Solution {
        public double maxAverageRatio(int[][] classes, int extraStudents) {
            /**
             * 题目所求的就是将额外的考试必过的学生插班到哪个班使得最终所有班级的平均通过率最大
             * 班级数量不会再改变，所以就是要求每个班的通过率之和最大
             * 假设某个班级有n个学生，m个学生通过，则通过率为: m / n
             * 如果添加x个必过的同学，则通过率变为: (m + x) / (n + x)
             * 所以通过率变化量为: (m + x) / (n + x) - m / n = x(n−m) / n(n+x)
             * 如果增加一个学生，则通过率变化量为: 1 / n(n+1)
             * 关键点在于其实给的学生越多，原来的通过率增加的越少，可以考虑使用优先队列来每次增加一个学生，然后队列里面保留
             * 增加一个学生时，选择通过率增加最多的班级
             */
            double res = 0;
            PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> {
                return Double.compare(b.addRation, a.addRation);
            });
            for (int i = 0; i < classes.length; i++) {
                int pass = classes[i][0];
                int total = classes[i][1];
                double ratio = (1.0d * pass) / total;
                double addRation = (1.0d * (total - pass)) / (total * (total + 1));
                pq.offer(new Node(i, addRation));
                // res += ratio;
            }

            // 依次放入额外学生，并更新通过率
            while (extraStudents > 0) {
                Node node = pq.poll();
                int pass = classes[node.index][0];
                int total = classes[node.index][1];
                pass += 1;
                total += 1;
                // 发现这种直接每次都加会导致精度丢失积累，最后再算了，这里不累加
                // res += node.addRation;

                node.addRation = (1.0d * (total - pass)) / (total * (total + 1));
                // 修改原班级通过学生和总学生
                classes[node.index][0] = pass;
                classes[node.index][1] = total;
                pq.offer(node);
                extraStudents--;
            }

            // 重新算一次精度更准一些
            while (!pq.isEmpty()) {
                Node top = pq.poll();
                res += 1.0 * classes[top.index][0] / classes[top.index][1] ;
            }


            return res / classes.length;
        }

        class Node {
            int index;
            double addRation;

            public Node(int index, double addRation) {
                this.index = index;
                this.addRation = addRation;
            }
        }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] classes = new int[][]{{583,868},{783,822},{65,262},{121,508},{461,780},{484,668}};
        int extraStudents = 8;
        System.out.println(s.maxAverageRatio(classes, extraStudents));
    }
}
