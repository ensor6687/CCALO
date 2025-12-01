package com.google.android.gms.internal.vision;

import com.google.common.base.Ascii;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public abstract class zzfe extends zzen {
    private static final Logger logger = Logger.getLogger(zzfe.class.getName());
    private static final boolean zzsr = zziu.zzhh();
    zzfg zzss;

    public static class zza extends zzfe {
        private final byte[] buffer;
        private final int limit;
        private final int offset;
        private int position;

        zza(byte[] bArr, int i, int i2) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i3 = i + i2;
            if ((i | i2 | (bArr.length - i3)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            this.buffer = bArr;
            this.offset = i;
            this.position = i;
            this.limit = i3;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public void flush() {
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void write(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.buffer, this.position, i2);
                this.position += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i, long j) throws IOException {
            zzd(i, 0);
            zze(j);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i, zzeo zzeoVar) throws IOException {
            zzd(i, 2);
            zza(zzeoVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i, zzhf zzhfVar) throws IOException {
            zzd(i, 2);
            zzb(zzhfVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        final void zza(int i, zzhf zzhfVar, zzhw zzhwVar) throws IOException {
            zzd(i, 2);
            zzec zzecVar = (zzec) zzhfVar;
            int iZzcf = zzecVar.zzcf();
            if (iZzcf == -1) {
                iZzcf = zzhwVar.zzp(zzecVar);
                zzecVar.zzy(iZzcf);
            }
            zzas(iZzcf);
            zzhwVar.zza(zzhfVar, this.zzss);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i, String str) throws IOException {
            zzd(i, 2);
            zzm(str);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(zzeo zzeoVar) throws IOException {
            zzas(zzeoVar.size());
            zzeoVar.zza(this);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        final void zza(zzhf zzhfVar, zzhw zzhwVar) throws IOException {
            zzec zzecVar = (zzec) zzhfVar;
            int iZzcf = zzecVar.zzcf();
            if (iZzcf == -1) {
                iZzcf = zzhwVar.zzp(zzecVar);
                zzecVar.zzy(iZzcf);
            }
            zzas(iZzcf);
            zzhwVar.zza(zzhfVar, this.zzss);
        }

        @Override // com.google.android.gms.internal.vision.zzen
        public final void zza(byte[] bArr, int i, int i2) throws IOException {
            write(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzar(int i) throws IOException {
            if (i >= 0) {
                zzas(i);
            } else {
                zze(i);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzas(int i) throws IOException {
            if (zzfe.zzsr && zzdz() >= 10) {
                while ((i & (-128)) != 0) {
                    byte[] bArr = this.buffer;
                    int i2 = this.position;
                    this.position = i2 + 1;
                    zziu.zza(bArr, i2, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i3 = this.position;
                this.position = i3 + 1;
                zziu.zza(bArr2, i3, (byte) i);
                return;
            }
            while ((i & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.buffer;
                    int i4 = this.position;
                    this.position = i4 + 1;
                    bArr3[i4] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
                }
            }
            byte[] bArr4 = this.buffer;
            int i5 = this.position;
            this.position = i5 + 1;
            bArr4[i5] = (byte) i;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzau(int i) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i2 = this.position;
                int i3 = i2 + 1;
                this.position = i3;
                bArr[i2] = (byte) i;
                int i4 = i2 + 2;
                this.position = i4;
                bArr[i3] = (byte) (i >> 8);
                int i5 = i2 + 3;
                this.position = i5;
                bArr[i4] = (byte) (i >> 16);
                this.position = i2 + 4;
                bArr[i5] = i >> Ascii.CAN;
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i, zzeo zzeoVar) throws IOException {
            zzd(1, 3);
            zzf(2, i);
            zza(3, zzeoVar);
            zzd(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i, zzhf zzhfVar) throws IOException {
            zzd(1, 3);
            zzf(2, i);
            zza(3, zzhfVar);
            zzd(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i, boolean z) throws IOException {
            zzd(i, 0);
            zzc(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(zzhf zzhfVar) throws IOException {
            zzas(zzhfVar.zzeq());
            zzhfVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzc(byte b) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i = this.position;
                this.position = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzc(int i, long j) throws IOException {
            zzd(i, 1);
            zzg(j);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzd(int i, int i2) throws IOException {
            zzas((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final int zzdz() {
            return this.limit - this.position;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zze(int i, int i2) throws IOException {
            zzd(i, 0);
            zzar(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zze(long j) throws IOException {
            if (zzfe.zzsr && zzdz() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.buffer;
                    int i = this.position;
                    this.position = i + 1;
                    zziu.zza(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i2 = this.position;
                this.position = i2 + 1;
                zziu.zza(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.buffer;
                    int i3 = this.position;
                    this.position = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
                }
            }
            byte[] bArr4 = this.buffer;
            int i4 = this.position;
            this.position = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        public final int zzec() {
            return this.position - this.offset;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzf(int i, int i2) throws IOException {
            zzd(i, 0);
            zzas(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzf(byte[] bArr, int i, int i2) throws IOException {
            zzas(i2);
            write(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzg(long j) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i = this.position;
                int i2 = i + 1;
                this.position = i2;
                bArr[i] = (byte) j;
                int i3 = i + 2;
                this.position = i3;
                bArr[i2] = (byte) (j >> 8);
                int i4 = i + 3;
                this.position = i4;
                bArr[i3] = (byte) (j >> 16);
                int i5 = i + 4;
                this.position = i5;
                bArr[i4] = (byte) (j >> 24);
                int i6 = i + 5;
                this.position = i6;
                bArr[i5] = (byte) (j >> 32);
                int i7 = i + 6;
                this.position = i7;
                bArr[i6] = (byte) (j >> 40);
                int i8 = i + 7;
                this.position = i8;
                bArr[i7] = (byte) (j >> 48);
                this.position = i + 8;
                bArr[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzh(int i, int i2) throws IOException {
            zzd(i, 5);
            zzau(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzm(String str) throws IOException {
            int i = this.position;
            try {
                int iZzax = zzax(str.length() * 3);
                int iZzax2 = zzax(str.length());
                if (iZzax2 != iZzax) {
                    zzas(zziw.zza(str));
                    this.position = zziw.zza(str, this.buffer, this.position, zzdz());
                    return;
                }
                int i2 = i + iZzax2;
                this.position = i2;
                int iZza = zziw.zza(str, this.buffer, i2, zzdz());
                this.position = i;
                zzas((iZza - i) - iZzax2);
                this.position = iZza;
            } catch (zzja e) {
                this.position = i;
                zza(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(e2);
            }
        }
    }

    public static final class zzb extends zza {
        private final ByteBuffer zzst;
        private int zzsu;

        zzb(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            this.zzst = byteBuffer;
            this.zzsu = byteBuffer.position();
        }

        @Override // com.google.android.gms.internal.vision.zzfe.zza, com.google.android.gms.internal.vision.zzfe
        public final void flush() {
            this.zzst.position(this.zzsu + zzec());
        }
    }

    public static class zzc extends IOException {
        zzc() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        zzc(String str) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        zzc(String str, Throwable th) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th);
        }

        zzc(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    public static final class zzd extends zzfe {
        private final int zzsu;
        private final ByteBuffer zzsv;
        private final ByteBuffer zzsw;

        zzd(ByteBuffer byteBuffer) {
            super();
            this.zzsv = byteBuffer;
            this.zzsw = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            this.zzsu = byteBuffer.position();
        }

        private final void zzo(String str) throws IOException {
            try {
                zziw.zza(str, this.zzsw);
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(e);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void flush() {
            this.zzsv.position(this.zzsw.position());
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void write(byte[] bArr, int i, int i2) throws IOException {
            try {
                this.zzsw.put(bArr, i, i2);
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(e);
            } catch (BufferOverflowException e2) {
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i, long j) throws IOException {
            zzd(i, 0);
            zze(j);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i, zzeo zzeoVar) throws IOException {
            zzd(i, 2);
            zza(zzeoVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i, zzhf zzhfVar) throws IOException {
            zzd(i, 2);
            zzb(zzhfVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        final void zza(int i, zzhf zzhfVar, zzhw zzhwVar) throws IOException {
            zzd(i, 2);
            zza(zzhfVar, zzhwVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i, String str) throws IOException {
            zzd(i, 2);
            zzm(str);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(zzeo zzeoVar) throws IOException {
            zzas(zzeoVar.size());
            zzeoVar.zza(this);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        final void zza(zzhf zzhfVar, zzhw zzhwVar) throws IOException {
            zzec zzecVar = (zzec) zzhfVar;
            int iZzcf = zzecVar.zzcf();
            if (iZzcf == -1) {
                iZzcf = zzhwVar.zzp(zzecVar);
                zzecVar.zzy(iZzcf);
            }
            zzas(iZzcf);
            zzhwVar.zza(zzhfVar, this.zzss);
        }

        @Override // com.google.android.gms.internal.vision.zzen
        public final void zza(byte[] bArr, int i, int i2) throws IOException {
            write(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzar(int i) throws IOException {
            if (i >= 0) {
                zzas(i);
            } else {
                zze(i);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzas(int i) throws IOException {
            while ((i & (-128)) != 0) {
                try {
                    this.zzsw.put((byte) ((i & 127) | 128));
                    i >>>= 7;
                } catch (BufferOverflowException e) {
                    throw new zzc(e);
                }
            }
            this.zzsw.put((byte) i);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzau(int i) throws IOException {
            try {
                this.zzsw.putInt(i);
            } catch (BufferOverflowException e) {
                throw new zzc(e);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i, zzeo zzeoVar) throws IOException {
            zzd(1, 3);
            zzf(2, i);
            zza(3, zzeoVar);
            zzd(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i, zzhf zzhfVar) throws IOException {
            zzd(1, 3);
            zzf(2, i);
            zza(3, zzhfVar);
            zzd(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i, boolean z) throws IOException {
            zzd(i, 0);
            zzc(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(zzhf zzhfVar) throws IOException {
            zzas(zzhfVar.zzeq());
            zzhfVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzc(byte b) throws IOException {
            try {
                this.zzsw.put(b);
            } catch (BufferOverflowException e) {
                throw new zzc(e);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzc(int i, long j) throws IOException {
            zzd(i, 1);
            zzg(j);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzd(int i, int i2) throws IOException {
            zzas((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final int zzdz() {
            return this.zzsw.remaining();
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zze(int i, int i2) throws IOException {
            zzd(i, 0);
            zzar(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zze(long j) throws IOException {
            while (((-128) & j) != 0) {
                try {
                    this.zzsw.put((byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                } catch (BufferOverflowException e) {
                    throw new zzc(e);
                }
            }
            this.zzsw.put((byte) j);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzf(int i, int i2) throws IOException {
            zzd(i, 0);
            zzas(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzf(byte[] bArr, int i, int i2) throws IOException {
            zzas(i2);
            write(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzg(long j) throws IOException {
            try {
                this.zzsw.putLong(j);
            } catch (BufferOverflowException e) {
                throw new zzc(e);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzh(int i, int i2) throws IOException {
            zzd(i, 5);
            zzau(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzm(String str) throws IOException {
            int iPosition = this.zzsw.position();
            try {
                int iZzax = zzax(str.length() * 3);
                int iZzax2 = zzax(str.length());
                if (iZzax2 != iZzax) {
                    zzas(zziw.zza(str));
                    zzo(str);
                    return;
                }
                int iPosition2 = this.zzsw.position() + iZzax2;
                this.zzsw.position(iPosition2);
                zzo(str);
                int iPosition3 = this.zzsw.position();
                this.zzsw.position(iPosition);
                zzas(iPosition3 - iPosition2);
                this.zzsw.position(iPosition3);
            } catch (zzja e) {
                this.zzsw.position(iPosition);
                zza(str, e);
            } catch (IllegalArgumentException e2) {
                throw new zzc(e2);
            }
        }
    }

    public static final class zze extends zzfe {
        private final ByteBuffer zzsv;
        private final ByteBuffer zzsw;
        private final long zzsx;
        private final long zzsy;
        private final long zzsz;
        private final long zzta;
        private long zztb;

        zze(ByteBuffer byteBuffer) {
            super();
            this.zzsv = byteBuffer;
            this.zzsw = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jZzb = zziu.zzb(byteBuffer);
            this.zzsx = jZzb;
            long jPosition = byteBuffer.position() + jZzb;
            this.zzsy = jPosition;
            long jLimit = jZzb + byteBuffer.limit();
            this.zzsz = jLimit;
            this.zzta = jLimit - 10;
            this.zztb = jPosition;
        }

        private final void zzn(long j) {
            this.zzsw.position((int) (j - this.zzsx));
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void flush() {
            this.zzsv.position((int) (this.zztb - this.zzsx));
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void write(byte[] bArr, int i, int i2) throws IOException {
            if (bArr != null && i >= 0 && i2 >= 0 && bArr.length - i2 >= i) {
                long j = i2;
                long j2 = this.zzsz - j;
                long j3 = this.zztb;
                if (j2 >= j3) {
                    zziu.zza(bArr, i, j3, j);
                    this.zztb += j;
                    return;
                }
            }
            if (bArr != null) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zztb), Long.valueOf(this.zzsz), Integer.valueOf(i2)));
            }
            throw new NullPointerException("value");
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i, long j) throws IOException {
            zzd(i, 0);
            zze(j);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i, zzeo zzeoVar) throws IOException {
            zzd(i, 2);
            zza(zzeoVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i, zzhf zzhfVar) throws IOException {
            zzd(i, 2);
            zzb(zzhfVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        final void zza(int i, zzhf zzhfVar, zzhw zzhwVar) throws IOException {
            zzd(i, 2);
            zza(zzhfVar, zzhwVar);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(int i, String str) throws IOException {
            zzd(i, 2);
            zzm(str);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zza(zzeo zzeoVar) throws IOException {
            zzas(zzeoVar.size());
            zzeoVar.zza(this);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        final void zza(zzhf zzhfVar, zzhw zzhwVar) throws IOException {
            zzec zzecVar = (zzec) zzhfVar;
            int iZzcf = zzecVar.zzcf();
            if (iZzcf == -1) {
                iZzcf = zzhwVar.zzp(zzecVar);
                zzecVar.zzy(iZzcf);
            }
            zzas(iZzcf);
            zzhwVar.zza(zzhfVar, this.zzss);
        }

        @Override // com.google.android.gms.internal.vision.zzen
        public final void zza(byte[] bArr, int i, int i2) throws IOException {
            write(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzar(int i) throws IOException {
            if (i >= 0) {
                zzas(i);
            } else {
                zze(i);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzas(int i) throws IOException {
            if (this.zztb <= this.zzta) {
                while ((i & (-128)) != 0) {
                    long j = this.zztb;
                    this.zztb = j + 1;
                    zziu.zza(j, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
                long j2 = this.zztb;
                this.zztb = 1 + j2;
                zziu.zza(j2, (byte) i);
                return;
            }
            while (true) {
                long j3 = this.zztb;
                if (j3 >= this.zzsz) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zztb), Long.valueOf(this.zzsz), 1));
                }
                if ((i & (-128)) == 0) {
                    this.zztb = 1 + j3;
                    zziu.zza(j3, (byte) i);
                    return;
                } else {
                    this.zztb = j3 + 1;
                    zziu.zza(j3, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzau(int i) throws IOException {
            this.zzsw.putInt((int) (this.zztb - this.zzsx), i);
            this.zztb += 4;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i, zzeo zzeoVar) throws IOException {
            zzd(1, 3);
            zzf(2, i);
            zza(3, zzeoVar);
            zzd(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i, zzhf zzhfVar) throws IOException {
            zzd(1, 3);
            zzf(2, i);
            zza(3, zzhfVar);
            zzd(1, 4);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(int i, boolean z) throws IOException {
            zzd(i, 0);
            zzc(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzb(zzhf zzhfVar) throws IOException {
            zzas(zzhfVar.zzeq());
            zzhfVar.zzb(this);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzc(byte b) throws IOException {
            long j = this.zztb;
            if (j >= this.zzsz) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zztb), Long.valueOf(this.zzsz), 1));
            }
            this.zztb = 1 + j;
            zziu.zza(j, b);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzc(int i, long j) throws IOException {
            zzd(i, 1);
            zzg(j);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzd(int i, int i2) throws IOException {
            zzas((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final int zzdz() {
            return (int) (this.zzsz - this.zztb);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zze(int i, int i2) throws IOException {
            zzd(i, 0);
            zzar(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zze(long j) throws IOException {
            if (this.zztb <= this.zzta) {
                while ((j & (-128)) != 0) {
                    long j2 = this.zztb;
                    this.zztb = j2 + 1;
                    zziu.zza(j2, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                long j3 = this.zztb;
                this.zztb = 1 + j3;
                zziu.zza(j3, (byte) j);
                return;
            }
            while (true) {
                long j4 = this.zztb;
                if (j4 >= this.zzsz) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.zztb), Long.valueOf(this.zzsz), 1));
                }
                if ((j & (-128)) == 0) {
                    this.zztb = 1 + j4;
                    zziu.zza(j4, (byte) j);
                    return;
                } else {
                    this.zztb = j4 + 1;
                    zziu.zza(j4, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
            }
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzf(int i, int i2) throws IOException {
            zzd(i, 0);
            zzas(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzf(byte[] bArr, int i, int i2) throws IOException {
            zzas(i2);
            write(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzg(long j) throws IOException {
            this.zzsw.putLong((int) (this.zztb - this.zzsx), j);
            this.zztb += 8;
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzh(int i, int i2) throws IOException {
            zzd(i, 5);
            zzau(i2);
        }

        @Override // com.google.android.gms.internal.vision.zzfe
        public final void zzm(String str) throws IOException {
            long j = this.zztb;
            try {
                int iZzax = zzax(str.length() * 3);
                int iZzax2 = zzax(str.length());
                if (iZzax2 != iZzax) {
                    int iZza = zziw.zza(str);
                    zzas(iZza);
                    zzn(this.zztb);
                    zziw.zza(str, this.zzsw);
                    this.zztb += iZza;
                    return;
                }
                int i = ((int) (this.zztb - this.zzsx)) + iZzax2;
                this.zzsw.position(i);
                zziw.zza(str, this.zzsw);
                int iPosition = this.zzsw.position() - i;
                zzas(iPosition);
                this.zztb += iPosition;
            } catch (zzja e) {
                this.zztb = j;
                zzn(j);
                zza(str, e);
            } catch (IllegalArgumentException e2) {
                throw new zzc(e2);
            } catch (IndexOutOfBoundsException e3) {
                throw new zzc(e3);
            }
        }
    }

    private zzfe() {
    }

    public static int zza(int i, zzgm zzgmVar) {
        int iZzav = zzav(i);
        int iZzeq = zzgmVar.zzeq();
        return iZzav + zzax(iZzeq) + iZzeq;
    }

    public static int zza(zzgm zzgmVar) {
        int iZzeq = zzgmVar.zzeq();
        return zzax(iZzeq) + iZzeq;
    }

    public static zzfe zza(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new zzb(byteBuffer);
        }
        if (!byteBuffer.isDirect() || byteBuffer.isReadOnly()) {
            throw new IllegalArgumentException("ByteBuffer is read-only");
        }
        return zziu.zzhi() ? new zze(byteBuffer) : new zzd(byteBuffer);
    }

    public static int zzav(int i) {
        return zzax(i << 3);
    }

    public static int zzaw(int i) {
        if (i >= 0) {
            return zzax(i);
        }
        return 10;
    }

    public static int zzax(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzay(int i) {
        return zzax(zzbc(i));
    }

    public static int zzaz(int i) {
        return 4;
    }

    public static int zzb(double d) {
        return 8;
    }

    public static int zzb(int i, double d) {
        return zzav(i) + 8;
    }

    public static int zzb(int i, float f) {
        return zzav(i) + 4;
    }

    public static int zzb(int i, zzgm zzgmVar) {
        return (zzav(1) << 1) + zzj(2, i) + zza(3, zzgmVar);
    }

    static int zzb(int i, zzhf zzhfVar, zzhw zzhwVar) {
        return zzav(i) + zzb(zzhfVar, zzhwVar);
    }

    public static int zzb(int i, String str) {
        return zzav(i) + zzn(str);
    }

    public static int zzb(zzeo zzeoVar) {
        int size = zzeoVar.size();
        return zzax(size) + size;
    }

    static int zzb(zzhf zzhfVar, zzhw zzhwVar) {
        zzec zzecVar = (zzec) zzhfVar;
        int iZzcf = zzecVar.zzcf();
        if (iZzcf == -1) {
            iZzcf = zzhwVar.zzp(zzecVar);
            zzecVar.zzy(iZzcf);
        }
        return zzax(iZzcf) + iZzcf;
    }

    public static int zzba(int i) {
        return 4;
    }

    public static int zzbb(int i) {
        return zzaw(i);
    }

    private static int zzbc(int i) {
        return (i >> 31) ^ (i << 1);
    }

    @Deprecated
    public static int zzbd(int i) {
        return zzax(i);
    }

    public static int zzc(int i, zzeo zzeoVar) {
        int iZzav = zzav(i);
        int size = zzeoVar.size();
        return iZzav + zzax(size) + size;
    }

    public static int zzc(int i, zzhf zzhfVar) {
        return zzav(i) + zzc(zzhfVar);
    }

    @Deprecated
    static int zzc(int i, zzhf zzhfVar, zzhw zzhwVar) {
        int iZzav = zzav(i) << 1;
        zzec zzecVar = (zzec) zzhfVar;
        int iZzcf = zzecVar.zzcf();
        if (iZzcf == -1) {
            iZzcf = zzhwVar.zzp(zzecVar);
            zzecVar.zzy(iZzcf);
        }
        return iZzav + iZzcf;
    }

    public static int zzc(int i, boolean z) {
        return zzav(i) + 1;
    }

    public static int zzc(zzhf zzhfVar) {
        int iZzeq = zzhfVar.zzeq();
        return zzax(iZzeq) + iZzeq;
    }

    public static int zzd(int i, long j) {
        return zzav(i) + zzi(j);
    }

    public static int zzd(int i, zzeo zzeoVar) {
        return (zzav(1) << 1) + zzj(2, i) + zzc(3, zzeoVar);
    }

    public static int zzd(int i, zzhf zzhfVar) {
        return (zzav(1) << 1) + zzj(2, i) + zzc(3, zzhfVar);
    }

    @Deprecated
    public static int zzd(zzhf zzhfVar) {
        return zzhfVar.zzeq();
    }

    public static int zze(int i, long j) {
        return zzav(i) + zzi(j);
    }

    public static int zzf(int i, long j) {
        return zzav(i) + zzi(zzm(j));
    }

    public static int zzg(float f) {
        return 4;
    }

    public static int zzg(int i, long j) {
        return zzav(i) + 8;
    }

    public static zzfe zzg(byte[] bArr) {
        return new zza(bArr, 0, bArr.length);
    }

    public static int zzh(int i, long j) {
        return zzav(i) + 8;
    }

    public static int zzh(long j) {
        return zzi(j);
    }

    public static int zzh(byte[] bArr) {
        int length = bArr.length;
        return zzax(length) + length;
    }

    public static int zzi(int i, int i2) {
        return zzav(i) + zzaw(i2);
    }

    public static int zzi(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int zzi(boolean z) {
        return 1;
    }

    public static int zzj(int i, int i2) {
        return zzav(i) + zzax(i2);
    }

    public static int zzj(long j) {
        return zzi(zzm(j));
    }

    public static int zzk(int i, int i2) {
        return zzav(i) + zzax(zzbc(i2));
    }

    public static int zzk(long j) {
        return 8;
    }

    public static int zzl(int i, int i2) {
        return zzav(i) + 4;
    }

    public static int zzl(long j) {
        return 8;
    }

    public static int zzm(int i, int i2) {
        return zzav(i) + 4;
    }

    private static long zzm(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int zzn(int i, int i2) {
        return zzav(i) + zzaw(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public static int zzn(String str) {
        int length;
        try {
            str = zziw.zza(str);
            length = str;
        } catch (zzja unused) {
            length = str.getBytes(zzga.UTF_8).length;
        }
        return zzax(length) + length;
    }

    public abstract void flush() throws IOException;

    public abstract void write(byte[] bArr, int i, int i2) throws IOException;

    public final void zza(double d) throws IOException {
        zzg(Double.doubleToRawLongBits(d));
    }

    public final void zza(int i, double d) throws IOException {
        zzc(i, Double.doubleToRawLongBits(d));
    }

    public final void zza(int i, float f) throws IOException {
        zzh(i, Float.floatToRawIntBits(f));
    }

    public abstract void zza(int i, long j) throws IOException;

    public abstract void zza(int i, zzeo zzeoVar) throws IOException;

    public abstract void zza(int i, zzhf zzhfVar) throws IOException;

    abstract void zza(int i, zzhf zzhfVar, zzhw zzhwVar) throws IOException;

    public abstract void zza(int i, String str) throws IOException;

    public abstract void zza(zzeo zzeoVar) throws IOException;

    abstract void zza(zzhf zzhfVar, zzhw zzhwVar) throws IOException;

    final void zza(String str, zzja zzjaVar) throws IOException {
        logger.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzjaVar);
        byte[] bytes = str.getBytes(zzga.UTF_8);
        try {
            zzas(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (zzc e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzc(e2);
        }
    }

    public abstract void zzar(int i) throws IOException;

    public abstract void zzas(int i) throws IOException;

    public final void zzat(int i) throws IOException {
        zzas(zzbc(i));
    }

    public abstract void zzau(int i) throws IOException;

    public final void zzb(int i, long j) throws IOException {
        zza(i, zzm(j));
    }

    public abstract void zzb(int i, zzeo zzeoVar) throws IOException;

    public abstract void zzb(int i, zzhf zzhfVar) throws IOException;

    public abstract void zzb(int i, boolean z) throws IOException;

    public abstract void zzb(zzhf zzhfVar) throws IOException;

    public abstract void zzc(byte b) throws IOException;

    public abstract void zzc(int i, long j) throws IOException;

    public abstract void zzd(int i, int i2) throws IOException;

    public abstract int zzdz();

    public abstract void zze(int i, int i2) throws IOException;

    public abstract void zze(long j) throws IOException;

    public final void zzea() {
        if (zzdz() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzf(float f) throws IOException {
        zzau(Float.floatToRawIntBits(f));
    }

    public abstract void zzf(int i, int i2) throws IOException;

    public final void zzf(long j) throws IOException {
        zze(zzm(j));
    }

    abstract void zzf(byte[] bArr, int i, int i2) throws IOException;

    public final void zzg(int i, int i2) throws IOException {
        zzf(i, zzbc(i2));
    }

    public abstract void zzg(long j) throws IOException;

    public abstract void zzh(int i, int i2) throws IOException;

    public final void zzh(boolean z) throws IOException {
        zzc(z ? (byte) 1 : (byte) 0);
    }

    public abstract void zzm(String str) throws IOException;
}
