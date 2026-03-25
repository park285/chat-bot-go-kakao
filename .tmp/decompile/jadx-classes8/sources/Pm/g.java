package Pm;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.alimtalk.AlimtalkType;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment;
import com.kakao.talk.util.IntentUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.AbstractC0820f;
import ry0.EnumC1925a;

/* JADX INFO: compiled from: DefaultViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00122\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010%\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010 R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"LPm/g;", "LOm/f;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "attachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "n", "(Landroid/view/ViewGroup;)V", "W", "", "x", "()Z", "w", "", "title", "b0", "(Ljava/lang/String;)V", "message", "isIllegal", "a0", "(Ljava/lang/String;Z)V", "Landroid/view/View$OnClickListener;", "listener", "Y", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "txtTitle", "k", "txtMessage", "l", "btn", "Landroid/widget/ImageView;", "m", "Landroid/widget/ImageView;", "iconView", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g extends AbstractC0820f {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public TextView txtTitle;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public TextView txtMessage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public TextView btn;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ImageView iconView;

    /* JADX INFO: compiled from: DefaultViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AlimtalkType.values().length];
            try {
                iArr[AlimtalkType.UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlimtalkType.ILLEGAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AlimtalkType.OMIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, AlimtalkAttachment alimtalkAttachment) {
        super(context, alimtalkAttachment);
        Intrinsics.j(context, "context");
        Intrinsics.j(alimtalkAttachment, "attachment");
    }

    public static /* synthetic */ void Z(g gVar, String str, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            onClickListener = null;
        }
        gVar.Y(str, onClickListener);
    }

    public static final void c0(g gVar, View view) {
        EnumC1925a.C002.action(311).h();
        gVar.getContext().startActivity(IntentUtils.f.a.a());
    }

    @Override // ry0.AbstractC0820f
    public void W(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        ImageView imageView = null;
        String strP = chatLog != null ? chatLog.p() : null;
        String message = p().getMessage();
        if (message != null) {
            if (StringsKt__StringsKt.z0(message)) {
                message = null;
            }
            if (message != null) {
                strP = message;
            }
        }
        int i = a.a[AlimtalkType.INSTANCE.d(p()).ordinal()];
        if (i == 1) {
            b0(getContext().getString(2132026366));
            String string = getContext().getString(2132021386);
            Intrinsics.i(string, "getString(...)");
            a0(string, false);
            ImageView imageView2 = this.iconView;
            if (imageView2 == null) {
                Intrinsics.B("iconView");
            } else {
                imageView = imageView2;
            }
            imageView.setVisibility(8);
            String string2 = getContext().getString(2132018062);
            Intrinsics.i(string2, "getString(...)");
            Y(string2, new View.OnClickListener() { // from class: Pm.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g.c0(this.C, view);
                }
            });
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            b0(strP);
            Z(this, null, null, 3, null);
            return;
        }
        if (strP != null && !StringsKt__StringsKt.z0(strP)) {
            b0(strP);
            Z(this, null, null, 3, null);
            return;
        }
        b0("");
        String string3 = getContext().getString(2132021387);
        Intrinsics.i(string3, "getString(...)");
        a0(string3, true);
        ImageView imageView3 = this.iconView;
        if (imageView3 == null) {
            Intrinsics.B("iconView");
            imageView3 = null;
        }
        imageView3.setVisibility(0);
        Z(this, null, null, 3, null);
    }

    public final void Y(String message, View.OnClickListener listener) {
        TextView textView = null;
        if (StringsKt__StringsKt.z0(message)) {
            TextView textView2 = this.btn;
            if (textView2 == null) {
                Intrinsics.B("btn");
            } else {
                textView = textView2;
            }
            s50.h.e(textView);
            return;
        }
        TextView textView3 = this.btn;
        if (textView3 == null) {
            Intrinsics.B("btn");
            textView3 = null;
        }
        s50.h.o(textView3);
        TextView textView4 = this.btn;
        if (textView4 == null) {
            Intrinsics.B("btn");
            textView4 = null;
        }
        textView4.setText(message);
        TextView textView5 = this.btn;
        if (textView5 == null) {
            Intrinsics.B("btn");
        } else {
            textView = textView5;
        }
        textView.setOnClickListener(listener);
    }

    public final void a0(String message, boolean isIllegal) {
        TextView textView = null;
        if (StringsKt__StringsKt.z0(message)) {
            TextView textView2 = this.txtMessage;
            if (textView2 == null) {
                Intrinsics.B("txtMessage");
            } else {
                textView = textView2;
            }
            s50.h.e(textView);
            return;
        }
        ImageView imageView = this.iconView;
        if (imageView == null) {
            Intrinsics.B("iconView");
            imageView = null;
        }
        imageView.setVisibility(isIllegal ? 0 : 8);
        TextView textView3 = this.txtMessage;
        if (textView3 == null) {
            Intrinsics.B("txtMessage");
            textView3 = null;
        }
        s50.h.o(textView3);
        TextView textView4 = this.txtMessage;
        if (textView4 == null) {
            Intrinsics.B("txtMessage");
            textView4 = null;
        }
        textView4.setText(message);
        float fA = com.kakao.talk.activity.setting.e.Companion.a();
        if (!isIllegal) {
            fA--;
        }
        TextView textView5 = this.txtMessage;
        if (textView5 == null) {
            Intrinsics.B("txtMessage");
        } else {
            textView = textView5;
        }
        textView.setTextSize(2, fA);
    }

    public final void b0(String title) {
        TextView textView = null;
        if (title == null || StringsKt__StringsKt.z0(title)) {
            TextView textView2 = this.txtTitle;
            if (textView2 == null) {
                Intrinsics.B("txtTitle");
            } else {
                textView = textView2;
            }
            s50.h.e(textView);
            return;
        }
        TextView textView3 = this.txtTitle;
        if (textView3 == null) {
            Intrinsics.B("txtTitle");
            textView3 = null;
        }
        s50.h.o(textView3);
        TextView textView4 = this.txtTitle;
        if (textView4 == null) {
            Intrinsics.B("txtTitle");
        } else {
            textView = textView4;
        }
        textView.setText(title);
    }

    @Override // ry0.AbstractC0820f
    public void n(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        getInflater().inflate(2131558848, layout, true);
        this.txtTitle = (TextView) layout.findViewById(2131362051);
        this.txtMessage = (TextView) layout.findViewById(2131362049);
        this.btn = (TextView) layout.findViewById(2131362546);
        this.iconView = (ImageView) layout.findViewById(2131364180);
    }

    @Override // ry0.AbstractC0820f
    public boolean w() {
        return AlimtalkType.INSTANCE.d(p()) != AlimtalkType.ILLEGAL;
    }

    @Override // ry0.AbstractC0820f
    public boolean x() {
        return false;
    }
}
