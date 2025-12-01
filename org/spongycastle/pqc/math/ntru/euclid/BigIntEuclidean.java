package org.spongycastle.pqc.math.ntru.euclid;

import java.math.BigInteger;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class BigIntEuclidean {
    public BigInteger gcd;
    public BigInteger x;
    public BigInteger y;

    private BigIntEuclidean() {
    }

    public static BigIntEuclidean calculate(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigInteger3 = BigInteger.ZERO;
        BigInteger bigInteger4 = BigInteger.ONE;
        BigInteger bigInteger5 = BigInteger.ONE;
        BigInteger bigInteger6 = BigInteger.ZERO;
        while (!bigInteger2.equals(BigInteger.ZERO)) {
            BigInteger[] bigIntegerArrDivideAndRemainder = bigInteger.divideAndRemainder(bigInteger2);
            BigInteger bigInteger7 = bigIntegerArrDivideAndRemainder[0];
            BigInteger bigInteger8 = bigIntegerArrDivideAndRemainder[1];
            BigInteger bigIntegerSubtract = bigInteger4.subtract(bigInteger7.multiply(bigInteger3));
            BigInteger bigIntegerSubtract2 = bigInteger6.subtract(bigInteger7.multiply(bigInteger5));
            bigInteger = bigInteger2;
            bigInteger2 = bigInteger8;
            bigInteger4 = bigInteger3;
            bigInteger3 = bigIntegerSubtract;
            bigInteger6 = bigInteger5;
            bigInteger5 = bigIntegerSubtract2;
        }
        BigIntEuclidean bigIntEuclidean = new BigIntEuclidean();
        bigIntEuclidean.x = bigInteger4;
        bigIntEuclidean.y = bigInteger6;
        bigIntEuclidean.gcd = bigInteger;
        return bigIntEuclidean;
    }
}
