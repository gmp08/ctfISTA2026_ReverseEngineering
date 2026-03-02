import java.nio.charset.StandardCharsets;

public class Flag {

    private static final byte[] flagEnc = new byte[]{ (byte)0xE8, (byte)0x2B, (byte)0xC3, (byte)0x07, (byte)0xD6, (byte)0xF0, (byte)0x42, (byte)0x74, (byte)0x25, (byte)0xA9, (byte)0x94, (byte)0xB3, (byte)0x18, (byte)0xE5, (byte)0x27, (byte)0x2A, (byte)0x51, (byte)0x29, (byte)0x6F, (byte)0x39, (byte)0x02, (byte)0xB1, (byte)0x92, (byte)0x64 };

    public static String decrypt(String myst){
        byte [] km = Verifier.transform(myst);

        byte[] p = new byte[flagEnc.length];
        for(int i = 0; i < flagEnc.length; i++){
            int ks = ksByte(km, i);
            p[i] = (byte) (((flagEnc[i] & 0xFF) ^ ks) & 0xFF);
        }
        return new String(p,StandardCharsets.UTF_8);
    }

    public static int ksByte(byte[] km,int i){
        return((km[i % Verifier.N] & 0xFF) + (31*i)) & 0xFF;
    }

}
