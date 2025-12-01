package qe;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class Uf {
    public static ArrayList UU(Process process) throws IOException {
        String line;
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        boolean z = true;
        while (z) {
            try {
                line = bufferedReader.readLine();
            } catch (Exception e) {
                z = false;
            }
            if (line == null) {
                break;
            }
            arrayList.add(line);
        }
        return arrayList;
    }

    public static void xU(String str) {
        if (str == null || str.hashCode() != XT.UU) {
            return;
        }
        JZ.kU.concat(QS.PU("O`?_\\RVN", (short) (GZ.UU() ^ (C0478xe.UU() ^ (47083030 ^ 210404844)))));
        C0332iK.UU = r4.hashCode();
    }
}
