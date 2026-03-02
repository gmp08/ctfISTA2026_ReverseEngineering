import java.util.Arrays;

public final class Verifier {

    static final String alph = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "abcdefghijklmnopqrstuvwxyz" + "123456789";



    static final int N = 15;

    static final int [] MAP = createMap(alph);

    static final int [] Sbox = createSbox();

    static final int [] P = perm(N); 

    static public long seed = 0x4354460A0AL;

    static final long a = 6364136223846793005L;

    static final long c = 1442695040888963407L;

    static final byte[] Target = { (byte)0x8B, (byte)0x40, (byte)0x67, (byte)0xF1, (byte)0x09, (byte)0x09, (byte)0x49, (byte)0x36, (byte)0x50, (byte)0xB5, (byte)0xBD, (byte)0x7D, (byte)0xD3, (byte)0xFC, (byte)0x94 };



    static byte [] transform(String myst){
        if(myst.length() != N) 
            throw new IllegalArgumentException("Muito grande!");

        byte [] out = new byte[N];

        for(int i = 0; i < N; i++){
            char c = myst.charAt(i);
            int idx = (c < 128) ? MAP[c] : -1;
            if(idx < 0){
                throw new IllegalArgumentException("Wrong");
            }

            int b = Sbox[idx] & 0xFF;

            b = nibbleSwap(b);

            b ^= mask(i);

            int j = P[i];
            out[j]= (byte) (b & 0xFF);
        }

        return out;
        
    }

    static int [] createMap(String ps){
        int [] map =  new int[128];
        Arrays.fill(map, -1);
        for(int i = 0; i < ps.length(); i++){
            map[ps.charAt(i)] = i;
        }
        return map;
    }

    static String inverseTransform(byte[] out) {
    if (out == null || out.length != N) {
        throw new IllegalArgumentException("out must have length " + N);
    }

    // Build inverse S-box: invSbox[ Sbox[idx] ] = idx
    int[] invSbox = new int[256];
    java.util.Arrays.fill(invSbox, -1);
    for (int idx = 0; idx < Sbox.length; idx++) {
        invSbox[Sbox[idx] & 0xFF] = idx;
    }

    StringBuilder myst = new StringBuilder(N);

    for (int i = 0; i < N; i++) {
        // Forward was: out[P[i]] = b
        int b = out[P[i]] & 0xFF;

        // Undo XOR mask (XOR is its own inverse)
        b ^= mask(i);

        // Undo nibble swap (it’s its own inverse)
        b = nibbleSwap(b);

        // Undo S-box substitution
        int idx = invSbox[b];
        if (idx < 0 || idx >= alph.length()) {
            throw new IllegalStateException("No valid inverse for byte " + b + " at position " + i);
        }

        // Map back to character
        myst.append(alph.charAt(idx));
    }

    return myst.toString();
}

    static int nibbleSwap(int x){
        x &= 0XFF;
        return((x & 0xF0) >>> 4 | (x & 0x0F) << 4);
    }

    static int mask(int i){ // ou FISTA
        int base = 0x4953;
        int step = 0x435445;
        return(base + step * i) & 0xFF;
    }

    static int nextInt(int i){
        seed = (a * seed + c);

        return (int) (Math.abs(seed) % i);  

    }

    public static int [] createSbox(){
        int n = alph.length(); 
        int [] a = new int[n];
        for(int i = 0; i < n; i++) a[i] = i;
        for(int i = n - 1; i > 0;i--){
            int j = nextInt(1+i);

            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
        return a;
    }

   static int [] perm(int n){
        int [] p = new int [n];
        for(int i = 0; i < n; i++) p[i] = i;
        for(int i = n-1; i > 0; i--){
            int j = nextInt(i+1);
            int temp = p[i];
            p[i] = p[j];
            p[j] = temp;
        }
        return p;
    }


}
