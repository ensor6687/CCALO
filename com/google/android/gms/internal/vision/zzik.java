package com.google.android.gms.internal.vision;

import org.apache.commons.io.IOUtils;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
final class zzik {
    static String zzd(zzeo zzeoVar) {
        zzil zzilVar = new zzil(zzeoVar);
        StringBuilder sb = new StringBuilder(zzilVar.size());
        for (int i = 0; i < zzilVar.size(); i++) {
            byte bZzai = zzilVar.zzai(i);
            if (bZzai == 34) {
                sb.append("\\\"");
            } else if (bZzai == 39) {
                sb.append("\\'");
            } else if (bZzai != 92) {
                switch (bZzai) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bZzai < 32 || bZzai > 126) {
                            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                            sb.append((char) (((bZzai >>> 6) & 3) + 48));
                            sb.append((char) (((bZzai >>> 3) & 7) + 48));
                            sb.append((char) ((bZzai & 7) + 48));
                            break;
                        } else {
                            sb.append((char) bZzai);
                            break;
                        }
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
