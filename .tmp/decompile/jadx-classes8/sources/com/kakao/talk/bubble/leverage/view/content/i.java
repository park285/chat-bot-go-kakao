package com.kakao.talk.bubble.leverage.view.content;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.util.IntentUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.EnumC1925a;

/* JADX INFO: compiled from: DefaultViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0019R\u0018\u0010(\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010!R\u0018\u0010*\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0019R\u0016\u0010-\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/i;", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "X0", "(Landroid/view/ViewGroup;)V", "", "T", "()Z", "V", "r", "V0", "LRm/a;", "type", "Y0", "(LRm/a;)Lkotlin/Unit;", "Landroid/widget/TextView;", "s", "Landroid/widget/TextView;", "titleView", "Landroid/widget/ImageView;", "t", "Landroid/widget/ImageView;", "iconView", "Landroid/view/View;", "u", "Landroid/view/View;", "firstDividerView", "v", "secondDividerView", "w", "messageView", "x", "buttonContainer", "y", "buttonView", "z", "LRm/a;", "leverageType", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class i extends n {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public TextView titleView;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public ImageView iconView;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public View firstDividerView;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public View secondDividerView;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public TextView messageView;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public View buttonContainer;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public TextView buttonView;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public Rm.a leverageType;

    /* JADX INFO: compiled from: DefaultViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Rm.a.values().length];
            try {
                iArr[Rm.a.UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Rm.a.ILLEGAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Rm.a.OMIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        this.leverageType = Rm.a.UPDATE;
    }

    private final void X0(ViewGroup layout) {
        this.titleView = (TextView) layout.findViewById(2131367154);
        this.firstDividerView = layout.findViewById(2131363277);
        this.secondDividerView = layout.findViewById(2131363278);
        this.iconView = (ImageView) layout.findViewById(2131364180);
        this.messageView = (TextView) layout.findViewById(2131365277);
        this.buttonContainer = layout.findViewById(2131362524);
        this.buttonView = (TextView) layout.findViewById(2131362546);
    }

    public static final void Z0(i iVar, View view) {
        EnumC1925a.C002.action(311).h();
        iVar.getContext().startActivity(IntentUtils.f.a.a());
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public boolean T() {
        return this.leverageType != Rm.a.ILLEGAL;
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public boolean V() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0150  */
    @Override // com.kakao.talk.bubble.leverage.view.content.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void V0(android.view.ViewGroup r14) {
        /*
            Method dump skipped, instruction units count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.view.content.i.V0(android.view.ViewGroup):void");
    }

    public final Unit Y0(Rm.a type) {
        int i = a.a[type.ordinal()];
        if (i == 1) {
            TextView textView = this.buttonView;
            if (textView == null) {
                return null;
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: Ym.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.kakao.talk.bubble.leverage.view.content.i.Z0(this.C, view);
                }
            });
            return Unit.a;
        }
        if (i == 2) {
            return Unit.a;
        }
        if (i != 3) {
            return Unit.a;
        }
        n.A0(this, this.buttonView, getLeverageInfo().getLink(), false, 4, null);
        return Unit.a;
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.r(layout);
        getInflater().inflate(2131558876, layout, true);
    }
}
