import java.nio.charset.StandardCharsets;

public class AuthorJ {

    public static void main(String[] args){
        String myst = "as23DsFA3afIRh7";

        String flag = "ctfISTA{mega_java_power}";

        byte [] target = Verifier.transform(myst);
        System.out.println("Target = " + toJavaByteArray(target));

        byte[] flagEnc = encryptFlag(flag.getBytes(StandardCharsets.UTF_8), myst);
        System.out.println("Flag_Enc = " + toJavaByteArray(flagEnc));

    }


    static byte[] encryptFlag(byte[] p, String myst){
        byte[] km = Verifier.transform(myst);
        byte[] enc = new byte[p.length];
        for(int i = 0; i<p.length;i++){
            int ks = Flag.ksByte(km, i);
            enc[i] = (byte) (((p[i] & 0xFF) ^ ks) & 0xFF);
        }
        return enc;
    }


    static String toJavaByteArray(byte[] b) {
        StringBuilder sb = new StringBuilder("{ ");
        for (int i = 0; i < b.length; i++) {
            sb.append(String.format("(byte)0x%02X", b[i] & 0xFF));
            if (i + 1 != b.length) sb.append(", ");
        }
        sb.append(" }");
        return sb.toString();
    }

}
