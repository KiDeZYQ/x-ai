package jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class JWTDemo {
    /**
     * jwt的详细说明，jwt一般由3部分组成
     * header
     * payload
     * signature
     * 具体来说
     * 1. header就是一个json：
     * {
     *   "alg": "HS256",
     *   "typ": "JWT"
     * }
     * alg：签名的加密方式
     * typ：表示这个令牌（token）的类型（type），JWT令牌统一写为JWT 最后将Header的json字符串进行Base64编码之后就得到了jwt的第一部分
     *
     * 2. Payload部分同样是一个json字符串，其中保存的是有效信息，这些信息主要包含三个部分：
     * - 标准中注册的声明
     * - 公共的声明
     * - 私有的声明
     * ----标准中注册的声明（JWT官方规定的字段）----
     * iss：jwt签发者
     * sub：jwt所面向的用户
     * aud：接收jwt的一方
     * exp：jwt的过期时间，这个过期时间必须要大于签发时间
     * nbf：定义在什么时间之前，该jwt都是不可用的
     * iat：jwt的签发时间
     * jti：jwt的唯一身份标识，主要用来作为一次性token，从而回避重放攻击
     * ---- 公共的声明 ----
     * 公共的声明可以添加任何的信息，一般添加用户的相关信息或其他业务需要的必要信息，但不建议添加敏感信息，因为该部分在客户端可解密。
     * ---- 私有的声明 ----
     * 私有声明是提供者和消费者所共同定义的声明，一般不建议存放敏感信息，因为base64是对称解密的，意味着该部分信息可以归类为明文信息。
     * Payload示例：
     *{
     *   "sub":"lee",
     *   "iss":"lee",
     *   "id":"123456",
     *   "exp":"1634015618",
     *   "iat":"1634008418",
     *   "jti":"e6880075-8092-4e34-a3d7-bd5bd8e04b0d",
     *   "userName":"admin"
     * }
     *
     * 3. Signature
     * jwt的第三部分就是签名部分，针对以下三个部分进行加密即可：
     *  Header（Base64编码后的）
     *  Payload（Base64编码后的）
     *  secret 将Base64编码后的Header和Payload用“.”进行连接，然后使用Header中的加密算法进行加盐secret加密。
     *  HMACSHA256(base64UrlEncode(header) + "." +base64UrlEncode(payload),secret)
     *
     *  JWT的使用：
     *  1. 客户端向服务端发送账号密码进行认证。
     *  2. 服务端在校验账号密码正确之后，生成token字符串返回给客户端
     *  3. 当客户端接收到服务端发来的jwt字符串之后，将其保存到Cookie或者localStorage里面，
     *      然后每次向服务器发送请求的时候都带上JWT，将jwt放到HTTP请求的头信息Authorization中。
     *      Authorization: Bearer <token>
     *
     */

    //私钥 生成签名的时候使用的秘钥secret，一般可以从本地配置文件中读取
    private final static String secret = "your-secret-key-must-be-at-least-256-bits-long!!!";

    private final static SecretKey key = Keys.hmacShaKeyFor(secret.getBytes());


    /**
     * 创建jwt
     */
    public static String createJwtToken(){

        // Header
        Map<String, Object> map = new HashMap<>();
        map.put("alg", "HS256");
        map.put("typ", "JWT");


        //Payload
        Map<String,Object> claims = new HashMap<String,Object>();

        //自定义数据，根据业务需要添加
        claims.put("id","123456");
        claims.put("userName", "admin");

        //标准中注册的声明
        claims.put("iss", "lee");

        //生成jwt
        /**
         * 老版本的写法
         */
        /**
        return Jwts.builder()
                .setHeader(map)         // 添加Header信息
                .setClaims(claims)      // 添加Payload信息
                .setId(UUID.randomUUID().toString()) // 设置jti：是JWT的唯一标识
                .setIssuedAt(new Date())       // 设置iat: jwt的签发时间
                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000)) // 设置exp：jwt过期时间，3600秒=1小时
                .setSubject("Jack")    //设置sub：代表这个jwt所面向的用户
                .signWith(SignatureAlgorithm.HS256, secret)//设置签名：通过签名算法和秘钥生成签名
                .compact();
         */
        // 2. Generate the modern JWT
        return Jwts.builder()
                .header().add(map).and()               // 👈 Replaces setHeader(map)
                .claims(claims)                        // 👈 Replaces setClaims(claims) (changed to lower-case)
                .id(UUID.randomUUID().toString())     // 👈 Replaces setId()
                .issuedAt(new Date())                  // 👈 Replaces setIssuedAt()
                .expiration(new Date(System.currentTimeMillis() + 3600 * 1000)) // 👈 Replaces setExpiration()
                .subject("Jack")                      // 👈 Replaces setSubject()
                .signWith(key)                         // 👈 Replaces signWith(SignatureAlgorithm.HS256, secret)
                .compact();
    }

    /**
     * 从jwt中获取 Payload 信息
     */
    private static Claims getClaimsFromJwt(String jwt) {
        Claims claims = null;
        try {
            // 老版本的写法
            // claims = Jwts.parser().setSigningKey(secret).parseClaimsJws(jwt).getBody();
            claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(jwt).getPayload();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return claims;
    }

    public static void main(String[] args) {
        String jwtToken = createJwtToken();
        // JWT Token: eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzM4NCJ9.eyJpc3MiOiJsZWUiLCJpZCI6IjEyMzQ1NiIsInVzZXJOYW1lIjoiYWRtaW4iLCJqdGkiOiI1YmFmMzYwMC1jNWEwLTQ4NWItOTk1Yi1hNjBkMWU0ODNlMWQiLCJpYXQiOjE3Nzk4OTI5NTcsImV4cCI6MTc3OTg5NjU1Nywic3ViIjoiSmFjayJ9.1qYZ4t6wNC13stCFMFYvePLTq0ydkQfCRYV_ScrbXni99jjPOXibb1D4YeBECMeV
        System.out.println("JWT Token: "+ jwtToken);
        System.out.println("=======================================================");

        Claims claims = getClaimsFromJwt(jwtToken);
        // claims: {iss=lee, id=123456, userName=admin, jti=5baf3600-c5a0-485b-995b-a60d1e483e1d, iat=1779892957, exp=1779896557, sub=Jack}
        System.out.println("claims: " + claims);
    }
}
