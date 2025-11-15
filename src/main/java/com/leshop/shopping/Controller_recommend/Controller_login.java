package com.leshop.shopping.Controller_recommend;
import com.leshop.shopping.*;
import com.leshop.shopping.Config.ImageConfig;

import com.leshop.shopping.Service_recommend.SignUpService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.FastByteArrayOutputStream;
import org.springframework.web.bind.annotation.*;
import com.google.code.kaptcha.Producer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@RestController
@RequestMapping("/login")
public class Controller_login {
    @Autowired  ImageConfig imageConfig;

    @Autowired
    private RedisCache redisCache;
    @Autowired
    private SignUpService signUpService;

    private static final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public static String encryptPassword(String password) {
        return passwordEncoder.encode(password);
    }

    /**
     * 验证密码是否匹配
     *
     * @param rawPassword 原始密码
     * @param encodedPassword 加密后的密码
     * @return 是否匹配
     */
    public static boolean matchesPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }


    @Resource(name="captchaProducer")
    private Producer captchaProducer;
    @Resource(name = "captchaProducerMath")
    private Producer captchaProducerMath;
@GetMapping("/image")
    public AjaxResult image(){
    AjaxResult ajax = AjaxResult.success();
    String captchaType = imageConfig.getCaptchaType();
    BufferedImage image = null;
    String capStr = null, code = null;
    String uuid = IdUtils.simpleUUID();
    String verifyKey = CacheConstants.CAPTCHA_CODE_KEY + uuid;
    if (captchaType.equals("math")){
        String capText = captchaProducerMath.createText();
        capStr = capText.substring(0, capText.lastIndexOf("@"));
        code = capText.substring(capText.lastIndexOf("@") + 1);
        image = captchaProducerMath.createImage(capStr);
    }
    else if ("char".equals(captchaType))
    {
        capStr = code = captchaProducer.createText();
        image = captchaProducer.createImage(capStr);
    }
    redisCache.setCacheObject(verifyKey, code, Constants.CAPTCHA_EXPIRATION, TimeUnit.MINUTES);
    // 转换流信息写出
    FastByteArrayOutputStream os = new FastByteArrayOutputStream();
    try
    {
        ImageIO.write(image, "jpg", os);
    }
    catch (IOException e)
    {
        return AjaxResult.error(e.getMessage());
    }

    ajax.put("uuid", uuid);
    ajax.put("img", Base64.encode(os.toByteArray()));
    return ajax;
}
//@PostMapping("/login")
//    public AjaxResult login(String username, String password, String code, String uuid){
//    AjaxResult ajax = AjaxResult.success();
//    // 生成令牌
//    String token = loginService.login(loginBody.getUsername(), loginBody.getPassword(), loginBody.getCode(),
//            loginBody.getUuid());
//    ajax.put(Constants.TOKEN, token);
//    return ajax;
//}
    @PostMapping("/signup")
    public AjaxResult signup(@RequestBody LoginBody loginBody){
    AjaxResult ajax = AjaxResult.success();
    String verifyKey = CacheConstants.CAPTCHA_CODE_KEY + StringUtils.nvl(loginBody.getUuid(), "");
    String captcha = redisCache.getCacheObject(verifyKey);
    if (captcha == null || !captcha.equals(loginBody.getCode())) {
            throw new RuntimeException("验证码错误");
    }
    if (signUpService.signUp(loginBody.getUsername(),loginBody.getPassword())==1){
        ajax.put("msg","注册成功");
    }
    else{
        ajax.put("msg","注册失败");
    }


    return ajax;




    }

}

