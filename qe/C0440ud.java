package qe;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: qe.ud, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class C0440ud {
    public static int bU(String str, int i, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt == ':') {
                return i;
            }
            if (cCharAt == '[') {
                do {
                    int i3 = 1;
                    while (i3 != 0) {
                        int i4 = i ^ i3;
                        i3 = (i & i3) << 1;
                        i = i4;
                    }
                    if (i >= i2) {
                        break;
                    }
                } while (str.charAt(i) != ']');
            }
            int i5 = 1;
            while (i5 != 0) {
                int i6 = i ^ i5;
                i5 = (i & i5) << 1;
                i = i6;
            }
        }
        return i2;
    }

    public static void kU(Set set, int i) {
        HashSet hashSet = new HashSet();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            int iIntValue = num.intValue();
            int i2 = ((~i) & iIntValue) | ((~iIntValue) & i);
            int iUU = Xe.UU();
            int i3 = ((~(-430336159)) & iUU) | ((~iUU) & (-430336159));
            while (true) {
                int iUU2 = KK.UU();
                int i4 = (1517892337 | 1275194770) & ((~1517892337) | (~1275194770));
                if (i3 > (((~i4) & iUU2) | ((~iUU2) & i4))) {
                    break;
                }
                if (i2 == i3) {
                    hashSet.add(num);
                }
                i3 = (i3 & 1) + (i3 | 1);
            }
            int iUU3 = qd.UU();
            int i5 = (743330086 | 135810433) & ((~743330086) | (~135810433));
            int i6 = ((~i5) & iUU3) | ((~iUU3) & i5);
            while (true) {
                int i7 = ((~15878819) & 849807631) | ((~849807631) & 15878819);
                if (i6 <= (((~844464160) & i7) | ((~i7) & 844464160))) {
                    if (i2 == i6) {
                        hashSet.add(num);
                    }
                    i6++;
                }
            }
        }
        int size = hashSet.size();
        int iUU4 = C0478xe.UU();
        if (size != (((~239396600) & iUU4) | ((~iUU4) & 239396600))) {
            int i8 = 1012215150 ^ 1554043730;
            if (hashSet.size() != (((~1626734146) & i8) | ((~i8) & 1626734146))) {
                return;
            }
        }
        set.removeAll(hashSet);
    }
}
