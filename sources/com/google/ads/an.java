package com.google.ads;

import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes.dex */
public class an {

    /* loaded from: classes.dex */
    public static class a extends Exception {
        public a() {
        }

        public a(Throwable th) {
            super(th);
        }
    }

    static void a(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) (bArr[i] ^ 68);
        }
    }

    public static byte[] a(String str) throws ap, a {
        byte[] a2 = aq.a(str);
        if (a2.length != 32) {
            throw new a();
        }
        byte[] bArr = new byte[16];
        ByteBuffer.wrap(a2, 4, 16).get(bArr);
        a(bArr);
        return bArr;
    }

    public static byte[] a(byte[] bArr, String str) throws a, ap {
        if (bArr.length != 16) {
            throw new a();
        }
        try {
            byte[] a2 = aq.a(str);
            if (a2.length <= 16) {
                throw new a();
            }
            ByteBuffer allocate = ByteBuffer.allocate(a2.length);
            allocate.put(a2);
            allocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[a2.length - 16];
            allocate.get(bArr2);
            allocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr2));
            return cipher.doFinal(bArr3);
        } catch (InvalidAlgorithmParameterException e) {
            throw new a(e);
        } catch (InvalidKeyException e2) {
            throw new a(e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new a(e3);
        } catch (BadPaddingException e4) {
            throw new a(e4);
        } catch (IllegalBlockSizeException e5) {
            throw new a(e5);
        } catch (NoSuchPaddingException e6) {
            throw new a(e6);
        }
    }
}
