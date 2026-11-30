/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.dao.pojo.ManagerCenters;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TokenUtil {
    public static final Logger LOGGER = LoggerFactory.getLogger(TokenUtil.class);
    public static final String SECRET_KEY = "pscptoken";
    public static final long EXPIRE_TIME = 20736000000L;

    public static String getUserName(String token) {
        DecodedJWT jwt = null;
        String userName = "";
        try {
            Map<String, Claim> userClaim;
            JWTVerifier verifier = JWT.require(Algorithm.HMAC256(SECRET_KEY)).build();
            jwt = verifier.verify(token);
            if (jwt != null && (userClaim = jwt.getClaims()) != null) {
                userName = userClaim.get("userName").asString();
            }
        }
        catch (IllegalArgumentException e1) {
            LOGGER.error("Token \u53c2\u6570\u5f02\u5e38", e1);
        }
        catch (Exception e) {
            throw new BusinessError("TokenUtil \u5df2\u5931\u6548");
        }
        return userName;
    }

    public static String getVenueCode(String token) {
        DecodedJWT jwt = null;
        String venueCode = "";
        try {
            Map<String, Claim> userClaim;
            JWTVerifier verifier = JWT.require(Algorithm.HMAC256(SECRET_KEY)).build();
            jwt = verifier.verify(token);
            if (jwt != null && (userClaim = jwt.getClaims()) != null) {
                venueCode = userClaim.get("venueCode").asString();
            }
        }
        catch (IllegalArgumentException e1) {
            LOGGER.error("Token \u53c2\u6570\u5f02\u5e38", e1);
        }
        catch (Exception e) {
            throw new BusinessError("TokenUtil \u5df2\u5931\u6548");
        }
        return venueCode;
    }

    public static Boolean verify(String token) {
        try {
            JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256(SECRET_KEY)).build();
            DecodedJWT decodedJWT = jwtVerifier.verify(token);
            LOGGER.debug("\u8ba4\u8bc1\u901a\u8fc7\uff0cuserName: {}, \u8fc7\u671f\u65f6\u95f4\uff1a{}", (Object)decodedJWT.getClaim("userName").asString(), (Object)decodedJWT.getExpiresAt());
        }
        catch (JWTVerificationException | IllegalArgumentException e) {
            return false;
        }
        return true;
    }

    public static String createToken(ManagerCenters managerCenters) {
        Date expireAt = new Date(System.currentTimeMillis() + 20736000000L);
        HashMap<String, Object> map = new HashMap<String, Object>();
        map.put("alg", "HS256");
        map.put("typ", "JWT");
        return JWT.create().withHeader(map).withClaim("userName", managerCenters.getUserName()).withClaim("password", managerCenters.getPassword()).withClaim("venueCode", managerCenters.getVenueCode()).withExpiresAt(expireAt).sign(Algorithm.HMAC256(SECRET_KEY));
    }

    public static String getOssAuthKey(String url) {
        String encryptedBase64 = "";
        try {
            byte[] keyBytes = Base64.getDecoder().decode(MkConfig.oosTokenPublicKey);
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            PublicKey publicKey = keyFactory.generatePublic(keySpec);
            String plainText = MkConfig.ossTokenAppID + ":" + url;
            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(1, publicKey);
            byte[] encryptedBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
            encryptedBase64 = Base64.getEncoder().encodeToString(encryptedBytes);
        }
        catch (Exception e) {
            LOGGER.error("TokenUtil::getOssAuthKey Error {}", (Object)e.getMessage());
        }
        return encryptedBase64;
    }
}

