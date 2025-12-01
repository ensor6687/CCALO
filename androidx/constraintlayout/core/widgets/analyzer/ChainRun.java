package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
public class ChainRun extends WidgetRun {
    private int chainStyle;
    ArrayList<WidgetRun> widgets;

    public ChainRun(ConstraintWidget constraintWidget, int i) {
        super(constraintWidget);
        this.widgets = new ArrayList<>();
        this.orientation = i;
        build();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.orientation == 0 ? "horizontal : " : "vertical : ");
        Iterator<WidgetRun> it2 = this.widgets.iterator();
        while (it2.hasNext()) {
            WidgetRun next = it2.next();
            sb.append("<");
            sb.append(next);
            sb.append("> ");
        }
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    boolean supportsWrapComputation() {
        int size = this.widgets.size();
        for (int i = 0; i < size; i++) {
            if (!this.widgets.get(i).supportsWrapComputation()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public long getWrapDimension() {
        int size = this.widgets.size();
        long wrapDimension = 0;
        for (int i = 0; i < size; i++) {
            wrapDimension = wrapDimension + r2.start.margin + this.widgets.get(i).getWrapDimension() + r2.end.margin;
        }
        return wrapDimension;
    }

    private void build() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.widget;
        ConstraintWidget previousChainMember = constraintWidget2.getPreviousChainMember(this.orientation);
        while (true) {
            constraintWidget = constraintWidget2;
            constraintWidget2 = previousChainMember;
            if (constraintWidget2 == null) {
                break;
            } else {
                previousChainMember = constraintWidget2.getPreviousChainMember(this.orientation);
            }
        }
        this.widget = constraintWidget;
        this.widgets.add(constraintWidget.getRun(this.orientation));
        ConstraintWidget nextChainMember = constraintWidget.getNextChainMember(this.orientation);
        while (nextChainMember != null) {
            this.widgets.add(nextChainMember.getRun(this.orientation));
            nextChainMember = nextChainMember.getNextChainMember(this.orientation);
        }
        Iterator<WidgetRun> it2 = this.widgets.iterator();
        while (it2.hasNext()) {
            WidgetRun next = it2.next();
            if (this.orientation == 0) {
                next.widget.horizontalChainRun = this;
            } else if (this.orientation == 1) {
                next.widget.verticalChainRun = this;
            }
        }
        if (this.orientation == 0 && ((ConstraintWidgetContainer) this.widget.getParent()).isRtl() && this.widgets.size() > 1) {
            ArrayList<WidgetRun> arrayList = this.widgets;
            this.widget = arrayList.get(arrayList.size() - 1).widget;
        }
        this.chainStyle = this.orientation == 0 ? this.widget.getHorizontalChainStyle() : this.widget.getVerticalChainStyle();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void clear() {
        this.runGroup = null;
        Iterator<WidgetRun> it2 = this.widgets.iterator();
        while (it2.hasNext()) {
            it2.next().clear();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void reset() {
        this.start.resolved = false;
        this.end.resolved = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0199, code lost:
    
        r0 = java.lang.Math.min(r13, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x019d, code lost:
    
        if (r0 == r1) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x019f, code lost:
    
        r17 = r17 + 1;
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01a2, code lost:
    
        r0.dimension.resolve(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01aa, code lost:
    
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01ac, code lost:
    
        r13 = r0.widget.mMatchConstraintMaxHeight;
        r14 = r0.widget.mMatchConstraintMinHeight;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01b9, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01bc, code lost:
    
        r3 = r3 - ((int) (((r11 - r19) / 2.0f) + 0.5f));
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01cb, code lost:
    
        if (r17 <= 0) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01cd, code lost:
    
        r5 = r5 - r17;
        r1 = 0;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01d1, code lost:
    
        if (r1 >= r9) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01d3, code lost:
    
        r2 = r22.widgets.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01e3, code lost:
    
        if (r2.widget.getVisibility() != 8) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01e5, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01e8, code lost:
    
        if (r1 <= 0) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01ea, code lost:
    
        if (r1 < r8) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01ec, code lost:
    
        r11 = r11 + r2.start.margin;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01f1, code lost:
    
        r11 = r11 + r2.dimension.value;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01f6, code lost:
    
        if (r1 >= r6) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01f8, code lost:
    
        if (r1 >= r7) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01fa, code lost:
    
        r11 = r11 + (-r2.end.margin);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0202, code lost:
    
        r1 = 0;
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0205, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0208, code lost:
    
        if (r22.chainStyle != 2) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x020a, code lost:
    
        if (r17 != 0) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x020c, code lost:
    
        r1 = 0;
        r22.chainStyle = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0211, code lost:
    
        if (r11 <= r19) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0213, code lost:
    
        r22.chainStyle = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0215, code lost:
    
        if (r4 <= 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0217, code lost:
    
        if (r5 != 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0219, code lost:
    
        if (r8 != r7) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x021b, code lost:
    
        r22.chainStyle = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x021d, code lost:
    
        r2 = r22.chainStyle;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0220, code lost:
    
        if (r2 != 1) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0222, code lost:
    
        if (r4 <= 1) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0224, code lost:
    
        r19 = (r19 - r11) / (r4 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0229, code lost:
    
        if (r5 <= 0) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x022b, code lost:
    
        r19 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x022d, code lost:
    
        if (r1 >= r9) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x022f, code lost:
    
        if (r20 == false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0231, code lost:
    
        r2 = r9 - (r1 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0235, code lost:
    
        r4 = r22.widgets.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0245, code lost:
    
        if (r4.widget.getVisibility() != 8) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0247, code lost:
    
        r4.start.resolve(r3);
        r4.end.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0251, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0254, code lost:
    
        if (r1 <= 0) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0256, code lost:
    
        if (r20 == false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0258, code lost:
    
        r3 = r3 - r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x025a, code lost:
    
        if (r1 <= 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x025c, code lost:
    
        if (r1 < r8) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x025e, code lost:
    
        if (r20 == false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0260, code lost:
    
        r3 = r3 - r4.start.margin;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0265, code lost:
    
        if (r20 == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0267, code lost:
    
        r4.end.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x026c, code lost:
    
        r5 = r4.dimension.value;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0274, code lost:
    
        if (r4.dimensionBehavior != androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0279, code lost:
    
        if (r4.matchConstraintsType != 1) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x027b, code lost:
    
        r5 = r4.dimension.wrapValue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x027f, code lost:
    
        if (r20 == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0281, code lost:
    
        r3 = r3 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0282, code lost:
    
        if (r20 == false) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0284, code lost:
    
        r4.start.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0289, code lost:
    
        r4.resolved = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x028c, code lost:
    
        if (r1 >= r6) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x028e, code lost:
    
        if (r1 >= r7) goto L296;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0290, code lost:
    
        if (r20 == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0292, code lost:
    
        r3 = r3 - (-r4.end.margin);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0299, code lost:
    
        r4.end.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x029f, code lost:
    
        r3 = r3 + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02a1, code lost:
    
        r4.start.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02a7, code lost:
    
        r3 = r3 + r4.start.margin;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02ad, code lost:
    
        r3 = r3 + r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02b0, code lost:
    
        r3 = r3 + (-r4.end.margin);
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x02b7, code lost:
    
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x02ba, code lost:
    
        if (r4 != 1) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02bc, code lost:
    
        r19 = (r19 - r11) / 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x02c3, code lost:
    
        r19 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x02c7, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x02ca, code lost:
    
        if (r2 != 0) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x02cc, code lost:
    
        r19 = (r19 - r11) / (r4 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x02d2, code lost:
    
        if (r5 <= 0) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x02d4, code lost:
    
        r19 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x02d6, code lost:
    
        if (r1 >= r9) goto L300;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x02d8, code lost:
    
        if (r20 == false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x02da, code lost:
    
        r2 = r9 - (r1 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x02de, code lost:
    
        r4 = r22.widgets.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x02ee, code lost:
    
        if (r4.widget.getVisibility() != 8) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02f0, code lost:
    
        r4.start.resolve(r3);
        r4.end.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x02fa, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02fd, code lost:
    
        if (r20 == false) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x02ff, code lost:
    
        r3 = r3 - r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0301, code lost:
    
        if (r1 <= 0) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0303, code lost:
    
        if (r1 < r8) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0305, code lost:
    
        if (r20 == false) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0307, code lost:
    
        r3 = r3 - r4.start.margin;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x030c, code lost:
    
        if (r20 == false) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x030e, code lost:
    
        r4.end.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0313, code lost:
    
        r5 = r4.dimension.value;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x031b, code lost:
    
        if (r4.dimensionBehavior != androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0320, code lost:
    
        if (r4.matchConstraintsType != 1) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0322, code lost:
    
        r5 = java.lang.Math.min(r5, r4.dimension.wrapValue);
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x032a, code lost:
    
        if (r20 == false) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x032c, code lost:
    
        r3 = r3 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x032d, code lost:
    
        if (r20 == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x032f, code lost:
    
        r4.start.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0334, code lost:
    
        if (r1 >= r6) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0336, code lost:
    
        if (r1 >= r7) goto L303;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0338, code lost:
    
        if (r20 == false) goto L219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x033a, code lost:
    
        r3 = r3 - (-r4.end.margin);
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0341, code lost:
    
        r4.end.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0347, code lost:
    
        r3 = r3 + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0349, code lost:
    
        r4.start.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x034f, code lost:
    
        r3 = r3 + r4.start.margin;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0355, code lost:
    
        r3 = r3 + r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0358, code lost:
    
        r3 = r3 + (-r4.end.margin);
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x035f, code lost:
    
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0363, code lost:
    
        if (r2 != 2) goto L315;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0367, code lost:
    
        if (r22.orientation != 0) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0369, code lost:
    
        r4 = r22.widget.getHorizontalBiasPercent();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x036f, code lost:
    
        if (r20 == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0371, code lost:
    
        r4 = 1.0f - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0375, code lost:
    
        r0 = (int) (((r19 - r11) * r4) + 0.5f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x037f, code lost:
    
        if (r0 < 0) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0381, code lost:
    
        if (r5 <= 0) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0383, code lost:
    
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0384, code lost:
    
        if (r20 == false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0386, code lost:
    
        r3 = r3 - r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0387, code lost:
    
        if (r1 >= r9) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0389, code lost:
    
        if (r20 == false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x038b, code lost:
    
        r2 = r9 - (r1 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x038f, code lost:
    
        r4 = r22.widgets.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x039f, code lost:
    
        if (r4.widget.getVisibility() != 8) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x03a1, code lost:
    
        r4.start.resolve(r3);
        r4.end.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x03ac, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x03af, code lost:
    
        if (r1 <= 0) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x03b1, code lost:
    
        if (r1 < r8) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x03b3, code lost:
    
        if (r20 == false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x03b5, code lost:
    
        r3 = r3 - r4.start.margin;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x03ba, code lost:
    
        if (r20 == false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x03bc, code lost:
    
        r4.end.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x03c1, code lost:
    
        r5 = r4.dimension.value;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x03c9, code lost:
    
        if (r4.dimensionBehavior != androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x03ce, code lost:
    
        if (r4.matchConstraintsType != 1) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x03d0, code lost:
    
        r5 = r4.dimension.wrapValue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x03d4, code lost:
    
        if (r20 == false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x03d6, code lost:
    
        r3 = r3 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x03d7, code lost:
    
        if (r20 == false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x03d9, code lost:
    
        r4.start.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x03de, code lost:
    
        if (r1 >= r6) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x03e0, code lost:
    
        if (r1 >= r7) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x03e2, code lost:
    
        if (r20 == false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x03e4, code lost:
    
        r3 = r3 - (-r4.end.margin);
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x03eb, code lost:
    
        r4.end.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x03f1, code lost:
    
        r3 = r3 + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x03f5, code lost:
    
        r4.start.resolve(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x03fb, code lost:
    
        r3 = r3 + r4.start.margin;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0401, code lost:
    
        r3 = r3 + (-r4.end.margin);
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0408, code lost:
    
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x040a, code lost:
    
        r3 = r3 + r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x040d, code lost:
    
        r4 = r22.widget.getVerticalBiasPercent();
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0102, code lost:
    
        r3 = r22.start.value;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0106, code lost:
    
        if (r20 == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0108, code lost:
    
        r3 = r22.end.value;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0110, code lost:
    
        if (r11 <= r19) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0114, code lost:
    
        if (r20 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0116, code lost:
    
        r3 = r3 + ((int) (((r11 - r19) / 2.0f) + 0.5f));
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x011d, code lost:
    
        if (r5 <= 0) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x011f, code lost:
    
        r12 = r19 - r11;
        r0 = (int) ((r12 / r5) + 0.5f);
        r2 = 0;
        r17 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x012c, code lost:
    
        if (r2 >= r9) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x012e, code lost:
    
        r0 = r22.widgets.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0144, code lost:
    
        if (r0.widget.getVisibility() != 8) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0146, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0152, code lost:
    
        if (r0.dimensionBehavior != androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x015a, code lost:
    
        if (r0.dimension.resolved != false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x015f, code lost:
    
        if (r18 <= 0.0f) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0161, code lost:
    
        r1 = (int) (((r0.widget.mWeight[r22.orientation] * r12) / r18) + 0.5f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0174, code lost:
    
        if (r22.orientation != 0) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0176, code lost:
    
        r13 = r0.widget.mMatchConstraintMaxWidth;
        r14 = r0.widget.mMatchConstraintMinWidth;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0187, code lost:
    
        if (r0.matchConstraintsType != 1) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0189, code lost:
    
        r0 = java.lang.Math.min(r1, r0.dimension.wrapValue);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0193, code lost:
    
        r0 = java.lang.Math.max(r14, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0197, code lost:
    
        if (r13 <= 0) goto L101;
     */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void update(androidx.constraintlayout.core.widgets.analyzer.Dependency r23) {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.ChainRun.update(androidx.constraintlayout.core.widgets.analyzer.Dependency):void");
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void applyToWidget() {
        for (int i = 0; i < this.widgets.size(); i++) {
            this.widgets.get(i).applyToWidget();
        }
    }

    private ConstraintWidget getFirstVisibleWidget() {
        for (int i = 0; i < this.widgets.size(); i++) {
            WidgetRun widgetRun = this.widgets.get(i);
            if (widgetRun.widget.getVisibility() != 8) {
                return widgetRun.widget;
            }
        }
        return null;
    }

    private ConstraintWidget getLastVisibleWidget() {
        for (int size = this.widgets.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = this.widgets.get(size);
            if (widgetRun.widget.getVisibility() != 8) {
                return widgetRun.widget;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void apply() {
        Iterator<WidgetRun> it2 = this.widgets.iterator();
        while (it2.hasNext()) {
            it2.next().apply();
        }
        int size = this.widgets.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = this.widgets.get(0).widget;
        ConstraintWidget constraintWidget2 = this.widgets.get(size - 1).widget;
        if (this.orientation == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.mLeft;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.mRight;
            DependencyNode target = getTarget(constraintAnchor, 0);
            int margin = constraintAnchor.getMargin();
            ConstraintWidget firstVisibleWidget = getFirstVisibleWidget();
            if (firstVisibleWidget != null) {
                margin = firstVisibleWidget.mLeft.getMargin();
            }
            if (target != null) {
                addTarget(this.start, target, margin);
            }
            DependencyNode target2 = getTarget(constraintAnchor2, 0);
            int margin2 = constraintAnchor2.getMargin();
            ConstraintWidget lastVisibleWidget = getLastVisibleWidget();
            if (lastVisibleWidget != null) {
                margin2 = lastVisibleWidget.mRight.getMargin();
            }
            if (target2 != null) {
                addTarget(this.end, target2, -margin2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.mTop;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.mBottom;
            DependencyNode target3 = getTarget(constraintAnchor3, 1);
            int margin3 = constraintAnchor3.getMargin();
            ConstraintWidget firstVisibleWidget2 = getFirstVisibleWidget();
            if (firstVisibleWidget2 != null) {
                margin3 = firstVisibleWidget2.mTop.getMargin();
            }
            if (target3 != null) {
                addTarget(this.start, target3, margin3);
            }
            DependencyNode target4 = getTarget(constraintAnchor4, 1);
            int margin4 = constraintAnchor4.getMargin();
            ConstraintWidget lastVisibleWidget2 = getLastVisibleWidget();
            if (lastVisibleWidget2 != null) {
                margin4 = lastVisibleWidget2.mBottom.getMargin();
            }
            if (target4 != null) {
                addTarget(this.end, target4, -margin4);
            }
        }
        this.start.updateDelegate = this;
        this.end.updateDelegate = this;
    }
}
