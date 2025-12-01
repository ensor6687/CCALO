package com.google.android.gms.internal.vision;

import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.google.common.base.Ascii;
import java.io.IOException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public final class zzjk {
    private final byte[] buffer;
    private final int zzacz;
    private final int zzada;
    private int zzadb;
    private int zzadc;
    private zzez zzadd;
    private int zzsf;
    private int zzsl;
    private int zzsn;
    private int zzso = Integer.MAX_VALUE;
    private int zzsg = 64;
    private int zzsh = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;

    private zzjk(byte[] bArr, int i, int i2) {
        this.buffer = bArr;
        this.zzacz = i;
        int i3 = i2 + i;
        this.zzadb = i3;
        this.zzada = i3;
        this.zzadc = i;
    }

    private final void zzap(int i) throws IOException {
        if (i < 0) {
            throw zzjs.zzhu();
        }
        int i2 = this.zzadc;
        int i3 = i2 + i;
        int i4 = this.zzso;
        if (i3 > i4) {
            zzap(i4 - i2);
            throw zzjs.zzht();
        }
        if (i > this.zzadb - i2) {
            throw zzjs.zzht();
        }
        this.zzadc = i2 + i;
    }

    private final void zzdx() {
        int i = this.zzadb + this.zzsl;
        this.zzadb = i;
        int i2 = this.zzso;
        if (i <= i2) {
            this.zzsl = 0;
            return;
        }
        int i3 = i - i2;
        this.zzsl = i3;
        this.zzadb = i - i3;
    }

    private final byte zzdy() throws IOException {
        int i = this.zzadc;
        if (i == this.zzadb) {
            throw zzjs.zzht();
        }
        byte[] bArr = this.buffer;
        this.zzadc = i + 1;
        return bArr[i];
    }

    public static zzjk zzk(byte[] bArr, int i, int i2) {
        return new zzjk(bArr, 0, i2);
    }

    public final int getPosition() {
        return this.zzadc - this.zzacz;
    }

    public final String readString() throws IOException {
        int iZzdt = zzdt();
        if (iZzdt < 0) {
            throw zzjs.zzhu();
        }
        if (iZzdt > this.zzadb - this.zzadc) {
            throw zzjs.zzht();
        }
        String str = new String(this.buffer, this.zzadc, iZzdt, zzjr.UTF_8);
        this.zzadc += iZzdt;
        return str;
    }

    public final <T extends zzfy<T, ?>> T zza(zzhq<T> zzhqVar) throws IOException {
        try {
            if (this.zzadd == null) {
                this.zzadd = zzez.zze(this.buffer, this.zzacz, this.zzada);
            }
            int iZzds = this.zzadd.zzds();
            int i = this.zzadc - this.zzacz;
            if (iZzds > i) {
                throw new IOException(String.format("CodedInputStream read ahead of CodedInputByteBufferNano: %s > %s", Integer.valueOf(iZzds), Integer.valueOf(i)));
            }
            this.zzadd.zzap(i - iZzds);
            this.zzadd.zzam(this.zzsg - this.zzsf);
            T t = (T) this.zzadd.zza(zzhqVar, zzfk.zzel());
            zzal(this.zzsn);
            return t;
        } catch (zzgf e) {
            throw new zzjs("", e);
        }
    }

    public final void zza(zzjt zzjtVar) throws IOException {
        int iZzdt = zzdt();
        if (this.zzsf >= this.zzsg) {
            throw new zzjs("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iZzan = zzan(iZzdt);
        this.zzsf++;
        zzjtVar.zza(this);
        zzak(0);
        this.zzsf--;
        zzao(iZzan);
    }

    public final void zzak(int i) throws zzjs {
        if (this.zzsn != i) {
            throw new zzjs("Protocol message end-group tag did not match expected tag.");
        }
    }

    public final boolean zzal(int i) throws IOException {
        int iZzdq;
        int i2 = i & 7;
        if (i2 == 0) {
            zzdt();
            return true;
        }
        if (i2 == 1) {
            zzdy();
            zzdy();
            zzdy();
            zzdy();
            zzdy();
            zzdy();
            zzdy();
            zzdy();
            return true;
        }
        if (i2 == 2) {
            zzap(zzdt());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw new zzjs("Protocol message tag had invalid wire type.");
            }
            zzdv();
            return true;
        }
        do {
            iZzdq = zzdq();
            if (iZzdq == 0) {
                break;
            }
        } while (zzal(iZzdq));
        zzak(((i >>> 3) << 3) | 4);
        return true;
    }

    public final int zzan(int i) throws zzjs {
        if (i < 0) {
            throw zzjs.zzhu();
        }
        int i2 = i + this.zzadc;
        int i3 = this.zzso;
        if (i2 > i3) {
            throw zzjs.zzht();
        }
        this.zzso = i2;
        zzdx();
        return i3;
    }

    public final void zzao(int i) {
        this.zzso = i;
        zzdx();
    }

    public final void zzbt(int i) {
        zzw(i, this.zzsn);
    }

    public final boolean zzcu() throws IOException {
        return zzdt() != 0;
    }

    public final int zzdq() throws IOException {
        if (this.zzadc == this.zzadb) {
            this.zzsn = 0;
            return 0;
        }
        int iZzdt = zzdt();
        this.zzsn = iZzdt;
        if (iZzdt != 0) {
            return iZzdt;
        }
        throw new zzjs("Protocol message contained an invalid tag (zero).");
    }

    public final int zzdt() throws IOException {
        int i;
        byte bZzdy = zzdy();
        if (bZzdy >= 0) {
            return bZzdy;
        }
        int i2 = bZzdy & 127;
        byte bZzdy2 = zzdy();
        if (bZzdy2 >= 0) {
            i = bZzdy2 << 7;
        } else {
            i2 |= (bZzdy2 & 127) << 7;
            byte bZzdy3 = zzdy();
            if (bZzdy3 >= 0) {
                i = bZzdy3 << Ascii.SO;
            } else {
                i2 |= (bZzdy3 & 127) << 14;
                byte bZzdy4 = zzdy();
                if (bZzdy4 < 0) {
                    byte bZzdy5 = zzdy();
                    int i3 = i2 | ((bZzdy4 & 127) << 21) | (bZzdy5 << Ascii.FS);
                    if (bZzdy5 >= 0) {
                        return i3;
                    }
                    for (int i4 = 0; i4 < 5; i4++) {
                        if (zzdy() >= 0) {
                            return i3;
                        }
                    }
                    throw zzjs.zzhv();
                }
                i = bZzdy4 << Ascii.NAK;
            }
        }
        return i2 | i;
    }

    public final long zzdu() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            j |= (r2 & 127) << i;
            if ((zzdy() & 128) == 0) {
                return j;
            }
        }
        throw zzjs.zzhv();
    }

    public final int zzdv() throws IOException {
        return (zzdy() & 255) | ((zzdy() & 255) << 8) | ((zzdy() & 255) << 16) | ((zzdy() & 255) << 24);
    }

    public final int zzhq() {
        int i = this.zzso;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.zzadc;
    }

    public final byte[] zzv(int i, int i2) {
        if (i2 == 0) {
            return zzjw.zzaea;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.buffer, this.zzacz + i, bArr, 0, i2);
        return bArr;
    }

    final void zzw(int i, int i2) {
        int i3 = this.zzadc;
        int i4 = this.zzacz;
        if (i > i3 - i4) {
            throw new IllegalArgumentException(new StringBuilder(50).append("Position ").append(i).append(" is beyond current ").append(this.zzadc - this.zzacz).toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(new StringBuilder(24).append("Bad position ").append(i).toString());
        }
        this.zzadc = i4 + i;
        this.zzsn = i2;
    }
}
