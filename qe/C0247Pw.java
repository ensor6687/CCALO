package qe;

import java.io.UnsupportedEncodingException;
import okhttp3.Protocol;

/* renamed from: qe.Pw, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public final class C0247Pw implements InterfaceC0313gN {
    public static final byte[] BU;
    static final int KU = 3;
    static final int PU = 3;
    static final int QU = 7;
    static final int UU = 1;
    static final int VU = 6;
    static final int XU = 9;
    static final int bU = 1;
    static final int gU = 2;
    static final int kU = 2;
    static final int uU = 0;
    static final int vU = 4;
    static final int xU = 8;

    static {
        try {
            BU = C0470xS.kU("ހށނ~hjoellrދތލ\u0007ljgkޓޔޕ\u000f||\u0002\u0004ޛޜޝ\u0016\u0005\u000b\u000bޢޣޤ \u007f\u0002\n\u0004\u0014\u0006ެޭޮ)\u001a\u0019\t\f\u000f\u07b5\u07b6\u07b73\u0010\u0013\u0014\u0017#(\u07bf߀߁E\u001a\u001d\u001e!-2k#)#57*:ߑߒߓX,/03?D}7A7D:@F@ߤߥߦk?BCFRW\u0011QGUO^KRQ߷߸߹|RUVYej$jZhbap\u0087\u0088\u0089\u0004cji\u008e\u008f\u0090\rjvw{\u0005\u0097\u0098\u0099\u001es\t\t}\u0006\n\u0002\u0014{\u0010\u0006\r\r¨©ª/\u0007\u0006\t\u000f\rU\r\u001a\u001a! \u001e\u001c¹º»=\u0018%%&\u001e\u001d/%,,ÇÈÉM&33:,6=v--@3×ØÙa6CCJ<FM\u0007@J@MCIOIëìíuJWW^PZa\u001b[Q_YhU\\[ÿĀā\b^kkrdnu/oism{pđĒē\u001cp}}\u0005v\u0001\bA\u0002\u0006zy\u000e\u0004\u000b\u000bĥĦħ+\u0005\u0012\u0012\u0019\u000b\u0015\u001cU\u0017\u000f`ĴĵĶ<\u0014!!(\u001a$+d+\u001b)#\"ŅņŇL%229+5<u>D<2ŕŖŗT64H:ŝŞş\\?O=DťŦŧfG[TJI[ůŰűqQe^XbVeźŻży]jhgƂƃƄ\u0002gotvƊƋƌ\u000epn6wl\u0001pvƖƗƘ#|zB\u0004\u0007|\u0003\u0001\u0005\u0002\u0002K\u0013\n\u0010\u0006\tƫƬƭ4\u0012\u0010W\u001a\u001c\u001c\u0014\\\u001e\u0013'\u0017\u001dƼƽƾ@#!h/\u001f-'&ǈǉǊW/-t>88;175966\u007fG>D:=ǟǠǡhI?RT\u000eORHNLPMMǰǱǲtZ^SRf\\ccǼǽǾ\u0005g\\t*dnrxcuhxȌȍȎ\u000fz}mt{pȖȗȘ%\u0005\b\u0006\u0010\u0012F{\u0011\u0011\u0006\u0004\u000e\u0015\u000b\u0006\u0005\u0019\u000bȬȭȮ<\u001b\u001e\u001c&(\\\u0012''\u001c$( 2\u001a.$++ɃɄɅE4$2,+ɌɍɎP=133A5Cɗɘə_H<LKS\b=CRDRɦɧɨiXKY^N\\ɰɱɲocUɶɷɸzihXae_mʁʂʃ\u0010tscqwkky5nxn{qw}wʖʗʘ\u001b\u000b\u0007~\u000bz~\u0001ʡʢʣ)\u0016\u0015\b\u0016Q\u0007\u000e\r\u0017\u001eʯʰʱ1%\u0011#+ʷʸʹ8-!\u001aʾʿˀC5 2/+1+ˉˊˋW@ABx.CC86@G=87K=˝˞˟aJCSHPF˧˨˩hNM]ˮ˯˰racQegf˸˹˺|*)*\u001bKĤ̃̄\bxhvxovv̍̎̏\u0014Ubc`@CAE̛̙̚\u001b\u000f\r\b̡̢̠%\u0011\u0017\u0005\u0010\u000e\t̪̫̬3\u001e\u0011!Z\u0012\u001f \u001d\u001c\u0019̸̹̺A$\u001f ,i\u001f+)7'͇͈͆K6:214:}}~\u0001\u0001\u0003\u0005\u0004\u0006\b\u0007\n\u000b\n\u0010\u000e\r\u0014\u0012\u0010\u0011\u0015\u0013\u0016\u0018\u0016\u001a\u001b\u0019\u001e\u001e\u001c\"!\u001f&$\"*(%(+(..+21.641:74>:88=;<@>@CADFDHIGLLJPOMTSORVRWYU[YX\\Jy\u001c\u001c[p&&\u001b#'\u001f+\u0019-#1!\\\u0007-&040%9/66zy~k\u001b=n\u0013@@G9CJ\n\b\ny(KSCC\u007f1GUQFTLV]Vd \u001d\u001e\u000f2RV\u0013FZgl]ln/,.\u001eTnbwwltxp\u0003nn?<@.U\u007f\u0004t|xy{\u0006LIN;j\r\u0013?f\u0011\u0018\u0012\tZVWHr\u0019 \u0012 \u001d\u0011\u001dQ\u0006\u0019',\u001c*X~-.,0soqa\u001139e\u0010596092<C55\u0007\u0003\u0007t)<JOC>A|3MAWCLPFHSM3KY\f3SQ\u0010>Se\u00146fi\u0018F[t\u001cGsm Kwo$F{n(\\o{\u0001-]r\u00051`\u0003\u000b5Z|{9JKVMNYPQBp\u0014\u0014RG|\u001f\u0010WL\u0005\u0014\u0014\\Q\u0007\u001c*aV}+#f[\u0010\u001f3k`\u001582pe\u000e\u0015\u001d-3A;944|F8LI\u0005?LFF\u0007EJ?FE\u0010RQK\u0011OTIPO\u001aV]U\u001bY^SZY$]`^%[kligbaukrr4~tt5k{|ywrq\u0006{\u0003\u0003D\u000f\u007f\r\u0007\u0007F\u0015\u000b\u000bK\u0015\u0007\u001b\u0018S\u0016\u0013\t\u0012\u0018V \u0012&#^\u001b\u0013)\u0015(\u0019)!).f,2 +)$25-;';-6+Cx.54\r8L<D\u0001:<>E;OA\tQCCIEKEWYL\\&__R\u001a&RXRdfYi3`kh'3427,1-wwj2214nx|I=<", (short) (Bf.UU() ^ (-20566))).getBytes(C0269Yv.UU.name());
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }

    private Object Hwz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 393:
                return new C0321gw((InterfaceC0229Jw) objArr[0], ((Boolean) objArr[1]).booleanValue());
            case 2941:
                return Protocol.SPDY_3;
            case 3757:
                return new C0297dw((InterfaceC0353jw) objArr[0], ((Boolean) objArr[1]).booleanValue());
            default:
                return null;
        }
    }

    @Override // qe.InterfaceC0313gN
    public Object mnz(int i, Object... objArr) {
        return Hwz(i, objArr);
    }
}
