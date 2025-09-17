package com.example.rsa.controller;

import com.example.rsa.dto.DecryptDto;
import com.example.rsa.dto.EncryptDto;
import com.example.rsa.dto.KeyPairDto;
import com.example.rsa.security.RsaUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.KeyPair;
import java.util.Base64;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class RsaController {

    private final KeyPair keyPair;

    @PostMapping("/encrypt")
    public String encrypt(@RequestBody EncryptDto dto) throws Exception {
        return RsaUtil.encrypt(dto.getPlainText(), keyPair.getPublic());
    }

    @PostMapping("/decrypt")
    public String decrypt(@RequestBody DecryptDto dto) throws Exception {
        return RsaUtil.decrypt(dto.getEncryptedText(), keyPair.getPrivate());
    }

//    @PostMapping("/keys")
//    public KeyPairDto keyPairDto() {
//        String pubicKey = Base64.getEncoder().encodeToString(keyPair.getPublic().getEncoded());
//        String privateKey = Base64.getEncoder().encodeToString(keyPair.getPrivate().getEncoded());
//        return new KeyPairDto(pubicKey, privateKey);
//    }
}
