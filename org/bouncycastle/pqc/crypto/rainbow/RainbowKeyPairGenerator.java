package org.bouncycastle.pqc.crypto.rainbow;

import java.lang.reflect.Array;
import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.pqc.crypto.rainbow.util.ComputeInField;
import org.bouncycastle.pqc.crypto.rainbow.util.GF2Field;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class RainbowKeyPairGenerator implements AsymmetricCipherKeyPairGenerator {
    private short[][] A1;
    private short[][] A1inv;
    private short[][] A2;
    private short[][] A2inv;
    private short[] b1;
    private short[] b2;
    private boolean initialized = false;
    private Layer[] layers;
    private int numOfLayers;
    private short[][] pub_quadratic;
    private short[] pub_scalar;
    private short[][] pub_singular;
    private RainbowKeyGenerationParameters rainbowParams;
    private SecureRandom sr;
    private int[] vi;

    private void compactPublicKey(short[][][] sArr) {
        int length = sArr.length;
        int length2 = sArr[0].length;
        this.pub_quadratic = (short[][]) Array.newInstance((Class<?>) Short.TYPE, length, ((length2 + 1) * length2) / 2);
        for (int i = 0; i < length; i++) {
            int i2 = 0;
            for (int i3 = 0; i3 < length2; i3++) {
                for (int i4 = i3; i4 < length2; i4++) {
                    short[][] sArr2 = this.pub_quadratic;
                    if (i4 == i3) {
                        sArr2[i][i2] = sArr[i][i3][i4];
                    } else {
                        short[] sArr3 = sArr2[i];
                        short[][] sArr4 = sArr[i];
                        sArr3[i2] = GF2Field.addElem(sArr4[i3][i4], sArr4[i4][i3]);
                    }
                    i2++;
                }
            }
        }
    }

    private void computePublicKey() {
        ComputeInField computeInField = new ComputeInField();
        int[] iArr = this.vi;
        int i = 0;
        int i2 = iArr[iArr.length - 1] - iArr[0];
        int i3 = iArr[iArr.length - 1];
        int i4 = 3;
        short[][][] sArr = (short[][][]) Array.newInstance((Class<?>) Short.TYPE, i2, i3, i3);
        this.pub_singular = (short[][]) Array.newInstance((Class<?>) Short.TYPE, i2, i3);
        this.pub_scalar = new short[i2];
        short[] sArr2 = new short[i3];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            Layer[] layerArr = this.layers;
            if (i5 >= layerArr.length) {
                break;
            }
            short[][][] coeffAlpha = layerArr[i5].getCoeffAlpha();
            short[][][] coeffBeta = this.layers[i5].getCoeffBeta();
            short[][] coeffGamma = this.layers[i5].getCoeffGamma();
            short[] coeffEta = this.layers[i5].getCoeffEta();
            int length = coeffAlpha[i].length;
            int length2 = coeffBeta[i].length;
            while (i < length) {
                for (int i7 = 0; i7 < length; i7++) {
                    for (int i8 = 0; i8 < length2; i8++) {
                        int i9 = i7 + length2;
                        short[] sArrMultVect = computeInField.multVect(coeffAlpha[i][i7][i8], this.A2[i9]);
                        int i10 = i6 + i;
                        sArr[i10] = computeInField.addSquareMatrix(sArr[i10], computeInField.multVects(sArrMultVect, this.A2[i8]));
                        short[] sArrMultVect2 = computeInField.multVect(this.b2[i8], sArrMultVect);
                        short[][] sArr3 = this.pub_singular;
                        sArr3[i10] = computeInField.addVect(sArrMultVect2, sArr3[i10]);
                        short[] sArrMultVect3 = computeInField.multVect(this.b2[i9], computeInField.multVect(coeffAlpha[i][i7][i8], this.A2[i8]));
                        short[][] sArr4 = this.pub_singular;
                        sArr4[i10] = computeInField.addVect(sArrMultVect3, sArr4[i10]);
                        short sMultElem = GF2Field.multElem(coeffAlpha[i][i7][i8], this.b2[i9]);
                        short[] sArr5 = this.pub_scalar;
                        sArr5[i10] = GF2Field.addElem(sArr5[i10], GF2Field.multElem(sMultElem, this.b2[i8]));
                    }
                }
                for (int i11 = 0; i11 < length2; i11++) {
                    for (int i12 = 0; i12 < length2; i12++) {
                        short[] sArrMultVect4 = computeInField.multVect(coeffBeta[i][i11][i12], this.A2[i11]);
                        int i13 = i6 + i;
                        sArr[i13] = computeInField.addSquareMatrix(sArr[i13], computeInField.multVects(sArrMultVect4, this.A2[i12]));
                        short[] sArrMultVect5 = computeInField.multVect(this.b2[i12], sArrMultVect4);
                        short[][] sArr6 = this.pub_singular;
                        sArr6[i13] = computeInField.addVect(sArrMultVect5, sArr6[i13]);
                        short[] sArrMultVect6 = computeInField.multVect(this.b2[i11], computeInField.multVect(coeffBeta[i][i11][i12], this.A2[i12]));
                        short[][] sArr7 = this.pub_singular;
                        sArr7[i13] = computeInField.addVect(sArrMultVect6, sArr7[i13]);
                        short sMultElem2 = GF2Field.multElem(coeffBeta[i][i11][i12], this.b2[i11]);
                        short[] sArr8 = this.pub_scalar;
                        sArr8[i13] = GF2Field.addElem(sArr8[i13], GF2Field.multElem(sMultElem2, this.b2[i12]));
                    }
                }
                for (int i14 = 0; i14 < length2 + length; i14++) {
                    short[] sArrMultVect7 = computeInField.multVect(coeffGamma[i][i14], this.A2[i14]);
                    short[][] sArr9 = this.pub_singular;
                    int i15 = i6 + i;
                    sArr9[i15] = computeInField.addVect(sArrMultVect7, sArr9[i15]);
                    short[] sArr10 = this.pub_scalar;
                    sArr10[i15] = GF2Field.addElem(sArr10[i15], GF2Field.multElem(coeffGamma[i][i14], this.b2[i14]));
                }
                short[] sArr11 = this.pub_scalar;
                int i16 = i6 + i;
                sArr11[i16] = GF2Field.addElem(sArr11[i16], coeffEta[i]);
                i++;
            }
            i6 += length;
            i5++;
            i = 0;
            i4 = 3;
        }
        int[] iArr2 = new int[i4];
        iArr2[2] = i3;
        iArr2[1] = i3;
        iArr2[0] = i2;
        short[][][] sArr12 = (short[][][]) Array.newInstance((Class<?>) Short.TYPE, iArr2);
        short[][] sArr13 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, i2, i3);
        short[] sArr14 = new short[i2];
        for (int i17 = 0; i17 < i2; i17++) {
            int i18 = 0;
            while (true) {
                short[][] sArr15 = this.A1;
                if (i18 < sArr15.length) {
                    sArr12[i17] = computeInField.addSquareMatrix(sArr12[i17], computeInField.multMatrix(sArr15[i17][i18], sArr[i18]));
                    sArr13[i17] = computeInField.addVect(sArr13[i17], computeInField.multVect(this.A1[i17][i18], this.pub_singular[i18]));
                    sArr14[i17] = GF2Field.addElem(sArr14[i17], GF2Field.multElem(this.A1[i17][i18], this.pub_scalar[i18]));
                    i18++;
                }
            }
            sArr14[i17] = GF2Field.addElem(sArr14[i17], this.b1[i17]);
        }
        this.pub_singular = sArr13;
        this.pub_scalar = sArr14;
        compactPublicKey(sArr12);
    }

    private void generateF() {
        this.layers = new Layer[this.numOfLayers];
        int i = 0;
        while (i < this.numOfLayers) {
            Layer[] layerArr = this.layers;
            int[] iArr = this.vi;
            int i2 = i + 1;
            layerArr[i] = new Layer(iArr[i], iArr[i2], this.sr);
            i = i2;
        }
    }

    private void generateL1() {
        int[] iArr = this.vi;
        int i = iArr[iArr.length - 1] - iArr[0];
        this.A1 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, i, i);
        this.A1inv = null;
        ComputeInField computeInField = new ComputeInField();
        while (this.A1inv == null) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < i; i3++) {
                    this.A1[i2][i3] = (short) (this.sr.nextInt() & 255);
                }
            }
            this.A1inv = computeInField.inverse(this.A1);
        }
        this.b1 = new short[i];
        for (int i4 = 0; i4 < i; i4++) {
            this.b1[i4] = (short) (this.sr.nextInt() & 255);
        }
    }

    private void generateL2() {
        int[] iArr = this.vi;
        int i = iArr[iArr.length - 1];
        this.A2 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, i, i);
        this.A2inv = null;
        ComputeInField computeInField = new ComputeInField();
        while (this.A2inv == null) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < i; i3++) {
                    this.A2[i2][i3] = (short) (this.sr.nextInt() & 255);
                }
            }
            this.A2inv = computeInField.inverse(this.A2);
        }
        this.b2 = new short[i];
        for (int i4 = 0; i4 < i; i4++) {
            this.b2[i4] = (short) (this.sr.nextInt() & 255);
        }
    }

    private void initializeDefault() {
        initialize(new RainbowKeyGenerationParameters(CryptoServicesRegistrar.getSecureRandom(), new RainbowParameters()));
    }

    private void keygen() {
        generateL1();
        generateL2();
        generateF();
        computePublicKey();
    }

    public AsymmetricCipherKeyPair genKeyPair() {
        if (!this.initialized) {
            initializeDefault();
        }
        keygen();
        RainbowPrivateKeyParameters rainbowPrivateKeyParameters = new RainbowPrivateKeyParameters(this.A1inv, this.b1, this.A2inv, this.b2, this.vi, this.layers);
        int[] iArr = this.vi;
        return new AsymmetricCipherKeyPair((AsymmetricKeyParameter) new RainbowPublicKeyParameters(iArr[iArr.length - 1] - iArr[0], this.pub_quadratic, this.pub_singular, this.pub_scalar), (AsymmetricKeyParameter) rainbowPrivateKeyParameters);
    }

    @Override // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
        return genKeyPair();
    }

    @Override // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters) {
        initialize(keyGenerationParameters);
    }

    public void initialize(KeyGenerationParameters keyGenerationParameters) {
        RainbowKeyGenerationParameters rainbowKeyGenerationParameters = (RainbowKeyGenerationParameters) keyGenerationParameters;
        this.rainbowParams = rainbowKeyGenerationParameters;
        this.sr = rainbowKeyGenerationParameters.getRandom();
        this.vi = this.rainbowParams.getParameters().getVi();
        this.numOfLayers = this.rainbowParams.getParameters().getNumOfLayers();
        this.initialized = true;
    }
}
