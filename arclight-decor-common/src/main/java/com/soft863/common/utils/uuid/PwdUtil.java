/**
 * fileName: PwdUtil.java
 * packageName: com.soft863.blsframework.admin.util
 * date: 2020/12/6
 * copyright(c) 2017-2020 863Soft
 */
package com.soft863.common.utils.uuid;

import cn.hutool.core.codec.Base64;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.TreeMap;

/**
 * @description:	密码解密工具
 * @author: MaFei
 * @data: 2020/12/6
 **/
@Slf4j
@Component
public class PwdUtil {
	private static final String KEY_ALGORITHM = "AES";
	private static final String DEFAULT_CIPHER_ALGORITHM = "AES/CBC/NOPadding";


	private static String decryptAES(String data, String pass) throws Exception {
		Cipher cipher = Cipher.getInstance(DEFAULT_CIPHER_ALGORITHM);
		SecretKeySpec keyspec = new SecretKeySpec(pass.getBytes(), KEY_ALGORITHM);
		IvParameterSpec ivspec = new IvParameterSpec(pass.getBytes());
		cipher.init(Cipher.DECRYPT_MODE, keyspec, ivspec);
		byte[] result = cipher.doFinal(Base64.decode(data.getBytes(StandardCharsets.UTF_8)));
		String s = new String(result, StandardCharsets.UTF_8).trim();
		return s;
	}

	/**
	 * 密码解密
	 * @param password	密码
	 * @return	解密密码字符串
	 */
	public String decodePwd(String password) {
		String decoded = null;
		try {
			decoded = decryptAES(password, "863softwarebl863");
		} catch (Exception e) {
			e.printStackTrace();
			log.error("密码解密失败:{}", password);
		}
		return decoded;
	}
	private static String encrypt(String message, String key) throws Exception{
		byte[] encval=null;
		SecretKeySpec skey = new SecretKeySpec(key.getBytes(), "AES");
		Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		cipher.init(Cipher.ENCRYPT_MODE,skey,new IvParameterSpec(key.getBytes()));   //iv here
		encval=cipher.doFinal(message.getBytes());
		String encryptedValue = Base64.encode(encval);
		return encryptedValue;

	}

	public static String generateAESKey() throws Exception {
		KeyGenerator keyGenerator = KeyGenerator.getInstance(KEY_ALGORITHM);
		keyGenerator.init(128); // 192 and 256 bits may not be available
		SecretKey secretKey = keyGenerator.generateKey();
		return Base64.encode(secretKey.getEncoded());
	}
	public static void main(String[] args) throws Exception {
		String appKey = "100003451";
		String appSecret = "59Mzx24F6GJaKapx5zNB2Grxau2P4wam";
		String api = "/api/study/course/study/records";
		long timestamp = System.currentTimeMillis();

		Map<String, Object> dataMap = new TreeMap<>();
		dataMap.put("companyUuid", 3451);
		dataMap.put("page", 1);
		dataMap.put("size", 100);
//		dataMap.put("ePid", "1111");
//		dataMap.put("test1", null);
//		dataMap.put("test2", "");
//		dataMap.put("name", "测试部门");

		StringBuilder data = new StringBuilder();
		for (Map.Entry<String, Object> entry : dataMap.entrySet()) {
			data.append(entry.getKey()).append(entry.getValue());
		}

		System.out.println(generateAESKey());
		System.out.println(encrypt("1231412415","MjmHgOzShlqbEqmI0NlG0A=="));
//		System.out.println(data);
//		String sign = encryptByMd5(appKey + api + appSecret + timestamp + data);
//
//		System.out.println(timestamp);
//
//		System.out.println(sign);
//		SimpleDateFormat dateFormat=new SimpleDateFormat("yyyy-MM-dd 00:00:00");
//		Date yesDay=DateUtils.getDateLater(new Date(),-1);
//		System.out.println(dateFormat.format(yesDay));
	}

	/**
	 * MD5加密 通过将盐值和密码进行加密，进行混淆
	 * 登录的时候就通过密码和数据库中的盐值进行拼接 进行MD5加密后的结果是否相同
	 * @param context
	 */
	public static String encryptByMd5(String context) {
		try {
			// 获取一个MD5消息摘要实例
			MessageDigest md = MessageDigest.getInstance("MD5");

			// 更新消息摘要，将输入的文本内容转换为字节数组并进行处理
			md.update(context.getBytes());

			// 计算消息摘要，得到MD5散列值
			byte[] encryContext = md.digest();

			int i;
			StringBuffer buf = new StringBuffer("");
			for (int offset = 0; offset < encryContext.length; offset++) {
				// 将字节值转换为无符号整数
				i = encryContext[offset];
				if (i < 0) {
					i += 256;  // 处理负值
				}
				if (i < 16) {
					buf.append("0");  // 补充前导0，以保证每个字节都被表示为两位十六进制数
				}
				buf.append(Integer.toHexString(i));  // 将字节值转换为十六进制字符串并追加到结果字符串
			}

			// 返回MD5散列值的十六进制表示
			return buf.toString();
		} catch (NoSuchAlgorithmException e) {
			// 处理NoSuchAlgorithmException异常，通常是因为指定的MD5算法不可用
			log.error(e.getMessage(), e);
			return  null;
		}
	}
}
