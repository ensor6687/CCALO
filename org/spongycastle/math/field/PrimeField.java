package org.spongycastle.math.field;

import java.math.BigInteger;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
class PrimeField implements FiniteField {
    protected final BigInteger characteristic;

    @Override // org.spongycastle.math.field.FiniteField
    public int getDimension() {
        return 1;
    }

    PrimeField(BigInteger bigInteger) {
        this.characteristic = bigInteger;
    }

    @Override // org.spongycastle.math.field.FiniteField
    public BigInteger getCharacteristic() {
        return this.characteristic;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PrimeField) {
            return this.characteristic.equals(((PrimeField) obj).characteristic);
        }
        return false;
    }

    public int hashCode() {
        return this.characteristic.hashCode();
    }
}
