package qe;

import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class KV extends Thread {
    /* JADX WARN: Illegal instructions before constructor call */
    public KV() {
        int iUU = Bf.UU();
        super(C0317gZ.KU("\u0011,).]\u0014\u001d/\u001d!\u001c&\u001d", (short) ((iUU | (-3582)) & ((~iUU) | (~(-3582))))));
        setDaemon(true);
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getId()" because "imPostDom" is null
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:169)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Failed to build post-dominance tree
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.core.dex.visitors.blocks.DominatorTree.build(DominatorTree.java:68)
    	at jadx.core.dex.visitors.blocks.PostDominatorTree.compute(PostDominatorTree.java:32)
    	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:92)
    	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
     */
    private java.lang.Object Jpz(int r4, java.lang.Object... r5) {
        /*
            r3 = this;
            r2 = 0
            r1 = -430309761(0xffffffffe659fe7f, float:-2.5736204E23)
            int r0 = qe.Xe.UU()
            r1 = r1 ^ r0
            int r4 = r4 % r1
            switch(r4) {
                case 4235: goto Le;
                default: goto Ld;
            }
        Ld:
            return r2
        Le:
            r0 = r3
        Lf:
            qe.pw r2 = qe.C0403pw.bU()     // Catch: java.lang.InterruptedException -> Lf
            if (r2 != 0) goto L16
            goto Lf
        L16:
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]     // Catch: java.lang.InterruptedException -> Lf
            r0 = 427467(0x685cb, float:5.99009E-40)
            r2.mnz(r0, r1)     // Catch: java.lang.InterruptedException -> Lf
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: qe.KV.Jpz(int, java.lang.Object[]):java.lang.Object");
    }

    public static Object Wpz(int i, Object... objArr) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 3:
                InputStream inputStream = (InputStream) objArr[0];
                String str = (String) objArr[1];
                KeyManager[] keyManagers = null;
                if (inputStream != null && str != null) {
                    int iUU = Xe.UU();
                    try {
                        KeyStore keyStore = KeyStore.getInstance(C0300eb.QU("NV]", (short) ((iUU | (-19679)) & ((~iUU) | (~(-19679))))));
                        keyStore.load(inputStream, str.toCharArray());
                        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
                        keyManagerFactory.init(keyStore, str.toCharArray());
                        keyManagers = keyManagerFactory.getKeyManagers();
                        break;
                    } catch (IOException e) {
                        e.printStackTrace();
                        return keyManagers;
                    } catch (KeyStoreException e2) {
                        e2.printStackTrace();
                        return keyManagers;
                    } catch (NoSuchAlgorithmException e3) {
                        e3.printStackTrace();
                        return keyManagers;
                    } catch (UnrecoverableKeyException e4) {
                        e4.printStackTrace();
                        return keyManagers;
                    } catch (CertificateException e5) {
                        e5.printStackTrace();
                        return keyManagers;
                    } catch (Exception e6) {
                        e6.printStackTrace();
                        return keyManagers;
                    }
                }
                break;
        }
        return null;
    }

    public Object mnz(int i, Object... objArr) {
        return Jpz(i, objArr);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Jpz(107235, new Object[0]);
    }
}
