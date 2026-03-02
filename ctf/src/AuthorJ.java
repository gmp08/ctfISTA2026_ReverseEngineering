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

    static String inverseTransform(byte[] out) {
    if (out == null || out.length != Verifier.N) {
        throw new IllegalArgumentException("out must have length " + Verifier.N);
    }

    // Build inverse S-box: invSbox[ Sbox[idx] ] = idx
    int[] invSbox = new int[256];
    java.util.Arrays.fill(invSbox, -1);
    for (int idx = 0; idx < Verifier.Sbox.length; idx++) {
        invSbox[Verifier.Sbox[idx] & 0xFF] = idx;
    }

    StringBuilder myst = new StringBuilder(Verifier.N);

    for (int i = 0; i < Verifier.N; i++) {
        // Forward was: out[P[i]] = b
        int b = out[Verifier.P[i]] & 0xFF;

        // Undo XOR mask (XOR is its own inverse)
        b ^= Verifier.mask(i);

        // Undo nibble swap (it’s its own inverse)
        b = Verifier.nibbleSwap(b);

        // Undo S-box substitution
        int idx = invSbox[b];
        if (idx < 0 || idx >= Verifier.alph.length()) {
            throw new IllegalStateException("No valid inverse for byte " + b + " at position " + i);
        }

        // Map back to character
        myst.append(Verifier.alph.charAt(idx));
    }

    return myst.toString();
}

}
