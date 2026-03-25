package Pm;

import Dr.a;
import Xm.a;
import an.C1579a;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkContent;
import com.kakao.talk.bubble.alimtalk.model.component.BigTextItem;
import com.kakao.talk.bubble.alimtalk.model.component.ButtonItem;
import com.kakao.talk.bubble.alimtalk.model.component.TextItem;
import com.kakao.talk.bubble.alimtalk.model.content.BasicContent;
import com.kakao.talk.bubble.leverage.model.component.AlimtalkHeader;
import com.kakao.talk.bubble.leverage.model.component.Button;
import com.kakao.talk.bubble.leverage.model.component.TextAttribute;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.imagekiller.h;
import com.kakao.talk.imagekiller.j;
import com.kakao.talk.model.kakaolink.b;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.util.KLinkify;
import com.kakao.talk.widget.CenterImageSpan;
import com.kakao.talk.widget.RoundedImageView;
import eA.C1938i;
import iq.EnumC2825b;
import iy0.s;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.AbstractC0820f;

/* JADX INFO: compiled from: BasicViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 `2\u00020\u0001:\u0001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\fJ%\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001f\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\u000fJ\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\u000fJ\u000f\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\u000fJ+\u0010+\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b1\u00100J!\u00105\u001a\u0002032\b\u00102\u001a\u0004\u0018\u00010-2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106R\u0016\u00109\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010;R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u00108R\u0016\u0010E\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010;R\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001b\u0010[\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006b"}, d2 = {"LPm/e;", "LOm/f;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "attachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "n", "(Landroid/view/ViewGroup;)V", "W", "e0", "()V", "d0", "Landroid/widget/ImageView;", "view", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "Landroid/widget/ImageView$ScaleType;", "scaleType", "i0", "(Landroid/widget/ImageView;Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Landroid/widget/ImageView$ScaleType;)V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "j0", "(Landroid/widget/ImageView;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Landroid/widget/ImageView$ScaleType;)V", "Landroid/view/View;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "r0", "(Landroid/view/View;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;)V", "u0", "v0", "t0", "p0", "Landroid/widget/TextView;", "textView", "", "text", "Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;", "textAttribute", "q0", "(Landroid/widget/TextView;Ljava/lang/CharSequence;Lcom/kakao/talk/bubble/leverage/model/component/TextAttribute;)V", "", "clickPos", "o0", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Ljava/lang/String;)V", "n0", "execUrl", "", "isExternalUrl", "m0", "(Ljava/lang/String;Z)Z", "j", "Landroid/view/ViewGroup;", "thumbnailLayout", "k", "Landroid/widget/TextView;", "txtDesc", "l", "txtTitle", "Landroid/widget/LinearLayout;", "m", "Landroid/widget/LinearLayout;", "ctTitle", "buttonContainer", "o", "headerTitle", "Lcom/kakao/talk/widget/RoundedImageView;", "p", "Lcom/kakao/talk/widget/RoundedImageView;", "headerBackground", "LXm/a;", "q", "LXm/a;", "thumbnailListLayout", "Landroid/graphics/Bitmap$Config;", "r", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Lcom/kakao/talk/imagekiller/h;", "s", "Lcom/kakao/talk/imagekiller/h;", "imageHttpWorker", "LyK/e;", "t", "Lkotlin/Lazy;", "g0", "()LyK/e;", "imageLoader", "Lcom/kakao/talk/bubble/alimtalk/model/content/BasicContent;", "f0", "()Lcom/kakao/talk/bubble/alimtalk/model/content/BasicContent;", "basicItem", "u", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e extends AbstractC0820f {
    public static final int v = 8;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ViewGroup thumbnailLayout;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public TextView txtDesc;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public TextView txtTitle;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public LinearLayout ctTitle;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ViewGroup buttonContainer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TextView headerTitle;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RoundedImageView headerBackground;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Xm.a thumbnailListLayout;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Bitmap.Config bitmapConfig;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public com.kakao.talk.imagekiller.h imageHttpWorker;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Lazy imageLoader;

    /* JADX INFO: compiled from: BasicViewItem.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR$\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014¨\u0006\u001d"}, d2 = {"Pm/e$b", "Lcom/kakao/talk/model/kakaolink/b$c;", "Lorg/json/JSONObject;", "b", "()Lorg/json/JSONObject;", "Lcom/kakao/talk/model/kakaolink/b$i;", "a", "Lcom/kakao/talk/model/kakaolink/b$i;", "getType", "()Lcom/kakao/talk/model/kakaolink/b$i;", "type", "", "Lcom/kakao/talk/model/kakaolink/b$d;", "[Lcom/kakao/talk/model/kakaolink/b$d;", "c", "()[Lcom/kakao/talk/model/kakaolink/b$d;", "actionInfos", "", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "url", "", "d", "Z", "()Z", "isAuth", "e", "dlgMsg", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements b.c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final b.i type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final b.d[] actionInfos;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String url;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean isAuth;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String dlgMsg;

        public b(PlusLink plusLink) {
            this.type = b.i.Companion.a(plusLink.getLat());
            String lca = plusLink.getLca();
            this.url = (lca == null || StringsKt__StringsKt.z0(lca)) ? plusLink.getLmo() : plusLink.getLca();
            this.isAuth = plusLink.g();
            this.dlgMsg = plusLink.getLad();
        }

        public JSONObject b() throws JSONException {
            return null;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public b.d[] getActionInfos() {
            return this.actionInfos;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsAuth() {
            return this.isAuth;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public String getDlgMsg() {
            return this.dlgMsg;
        }

        public b.i getType() {
            return this.type;
        }

        public String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: BasicViewItem.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Pm/e$c", "LXm/a$b;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "", "viewItem", "", "a", "(Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Ljava/lang/Object;)F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements a.b {
        public c() {
        }

        @Override // Xm.a.b
        public float a(Thumbnail thumbnail, Object viewItem) {
            Intrinsics.j(viewItem, "viewItem");
            float width = (thumbnail == null || thumbnail.getWidth() == 0) ? 1.0f : thumbnail.getWidth() / thumbnail.getHeight();
            if (e.this.f0().r()) {
                return 1.0f;
            }
            return thumbnail != null ? thumbnail.e() : false ? e.this.getContext().getResources().getDimensionPixelSize(2131165350) / ((int) (38 * Resources.getSystem().getDisplayMetrics().density)) : Math.min(Math.max(width, 0.75f), 2.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, AlimtalkAttachment alimtalkAttachment) {
        super(context, alimtalkAttachment);
        Intrinsics.j(context, "context");
        Intrinsics.j(alimtalkAttachment, "attachment");
        this.thumbnailListLayout = new Xm.a(f0().getThumbnailCnt(), f0().q());
        this.bitmapConfig = Bitmap.Config.ARGB_8888;
        this.imageHttpWorker = new com.kakao.talk.imagekiller.h(App.I.a());
        this.imageLoader = LazyKt__LazyJVMKt.b(new Function0() { // from class: Pm.a
            public final Object invoke() {
                return e.h0();
            }
        });
    }

    public static final yK.e h0() {
        return yK.e.e(yK.c.a.f().o(), 0, 1, (Object) null);
    }

    public static final void k0(e eVar, ImageView.ScaleType scaleType, ImageView imageView, boolean z, h.a aVar) {
        if (z) {
            imageView.setScaleType(scaleType);
        } else {
            imageView.setImageDrawable(new ColorDrawable(D2.b.getColor(eVar.getContext(), 2131099885)));
        }
    }

    public static final void l0(e eVar, ImageView.ScaleType scaleType, ImageView imageView, boolean z, h.a aVar) {
        if (z) {
            imageView.setScaleType(scaleType);
        } else {
            imageView.setImageDrawable(new ColorDrawable(D2.b.getColor(eVar.getContext(), 2131099885)));
        }
    }

    public static final void s0(PlusLink plusLink, e eVar, View view) {
        String lca;
        String lmo;
        String lew;
        String str = null;
        if (plusLink != null && (((lca = plusLink.getLca()) == null || StringsKt__StringsKt.z0(lca)) && (((lmo = plusLink.getLmo()) == null || StringsKt__StringsKt.z0(lmo)) && ((lew = plusLink.getLew()) == null || StringsKt__StringsKt.z0(lew))))) {
            plusLink = null;
        }
        if (plusLink == null || !eVar.p().o()) {
            return;
        }
        if (view.getTag(2131362048) != null) {
            Object tag = view.getTag(2131362048);
            Intrinsics.h(tag, "null cannot be cast to non-null type kotlin.String");
            str = (String) tag;
        }
        String lat = plusLink.getLat();
        if (lat == null || StringsKt__StringsKt.z0(lat)) {
            eVar.n0(plusLink, str);
        } else {
            eVar.o0(plusLink, str);
        }
    }

    @Override // ry0.AbstractC0820f
    public void W(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        u0();
        v0(layout);
        t0();
        p0();
    }

    public final void d0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        this.headerTitle = (TextView) layout.findViewById(2131367576);
        this.headerBackground = layout.findViewById(2131362143);
    }

    public final void e0() {
        String strB;
        List<ButtonItem> listL = f0().l(p());
        List<ButtonItem> list = listL;
        ViewGroup viewGroup = null;
        if (list == null || list.isEmpty()) {
            ViewGroup viewGroup2 = this.buttonContainer;
            if (viewGroup2 == null) {
                Intrinsics.B("buttonContainer");
            } else {
                viewGroup = viewGroup2;
            }
            s50.h.e(viewGroup);
            return;
        }
        ViewGroup viewGroup3 = this.buttonContainer;
        if (viewGroup3 == null) {
            Intrinsics.B("buttonContainer");
            viewGroup3 = null;
        }
        s50.h.o(viewGroup3);
        ViewGroup viewGroup4 = this.buttonContainer;
        if (viewGroup4 == null) {
            Intrinsics.B("buttonContainer");
            viewGroup4 = null;
        }
        viewGroup4.removeAllViews();
        int size = list.size();
        int i = 0;
        while (i < size) {
            ButtonItem buttonItem = listL.get(i);
            LayoutInflater inflater = getInflater();
            ViewGroup viewGroup5 = this.buttonContainer;
            if (viewGroup5 == null) {
                Intrinsics.B("buttonContainer");
                viewGroup5 = null;
            }
            View viewInflate = inflater.inflate(2131558907, viewGroup5, false);
            int i2 = i + 1;
            String value = C1579a.EnumC0202a.ButtonList.getValue(i2);
            Button button = buttonItem.getButton();
            if (button == null || (strB = button.b()) == null) {
                strB = "";
            }
            viewInflate.setTag(2131362048, value + strB);
            ViewGroup viewGroup6 = this.buttonContainer;
            if (viewGroup6 == null) {
                Intrinsics.B("buttonContainer");
                viewGroup6 = null;
            }
            viewGroup6.addView(viewInflate);
            if (listL.size() == 1) {
                ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
            } else if (listL.size() > 1 && i < listL.size() - 1) {
                ViewGroup.LayoutParams layoutParams2 = viewInflate.getLayoutParams();
                Intrinsics.h(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (int) (4 * Resources.getSystem().getDisplayMetrics().density);
            }
            i = i2;
        }
    }

    public final BasicContent f0() {
        AlimtalkAttachment attachment = getAttachment();
        AlimtalkContent content = attachment != null ? attachment.getContent() : null;
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.alimtalk.model.content.BasicContent");
        return (BasicContent) content;
    }

    public final yK.e g0() {
        return (yK.e) this.imageLoader.getValue();
    }

    public final void i0(ImageView view, Thumbnail thumbnail, final ImageView.ScaleType scaleType) {
        Intrinsics.j(view, "view");
        Intrinsics.j(thumbnail, "thumbnail");
        Intrinsics.j(scaleType, "scaleType");
        h.a aVar = new h.a(thumbnail.getThumbnailUrl());
        int width = thumbnail.getWidth();
        int height = thumbnail.getHeight();
        if (3840000 < width * height * L00.m.c(this.bitmapConfig)) {
            width /= 2;
            height /= 2;
        }
        aVar.u(width);
        aVar.s(height);
        com.kakao.talk.imagekiller.h hVar = this.imageHttpWorker;
        hVar.z(2131231856);
        hVar.p(aVar, view, new j.g() { // from class: Pm.b
            public final void b0(ImageView imageView, boolean z, Object obj) {
                e.k0(this.C, scaleType, imageView, z, (h.a) obj);
            }
        });
    }

    public final void j0(ImageView view, PlusThumbnail thumbnail, final ImageView.ScaleType scaleType) {
        Intrinsics.j(view, "view");
        Intrinsics.j(thumbnail, "thumbnail");
        Intrinsics.j(scaleType, "scaleType");
        h.a aVar = new h.a(thumbnail.getThumbnailUrl());
        int width = thumbnail.getWidth();
        int height = thumbnail.getHeight();
        if (3840000 < width * height * L00.m.c(this.bitmapConfig)) {
            width /= 2;
            height /= 2;
        }
        aVar.u(width);
        aVar.s(height);
        com.kakao.talk.imagekiller.h hVar = this.imageHttpWorker;
        hVar.z(2131231856);
        hVar.p(aVar, view, new j.g() { // from class: Pm.c
            public final void b0(ImageView imageView, boolean z, Object obj) {
                e.l0(this.C, scaleType, imageView, z, (h.a) obj);
            }
        });
    }

    public final boolean m0(String execUrl, boolean isExternalUrl) {
        if (execUrl == null || execUrl.length() == 0 || s.W(execUrl, "file://", true)) {
            return false;
        }
        Uri uri = Uri.parse(execUrl);
        if (Bh.f.R.a(execUrl)) {
            Tp.a.a.b(new C1938i(28, execUrl));
            return true;
        }
        if (isExternalUrl) {
            Intrinsics.g(uri);
            getContext().startActivity(Dr.c.m(uri));
            return true;
        }
        HashMap map = new HashMap();
        map.put("BillingReferer", "talk_chatroom_msg");
        map.put("chatRoomId", String.valueOf(s().getId()));
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        if (chatLog != null) {
            String message = chatLog.getMessage();
            if (message == null) {
                message = "";
            }
            map.put("message", message);
            String attachment = chatLog.getAttachment();
            map.put("attachment", attachment != null ? attachment : "");
            map.put("chatLogType", String.valueOf(chatLog.getType()));
        }
        Intent uri2 = null;
        if (Intrinsics.e("kakaobot", uri.getScheme())) {
            gf.f fVar = gf.f.a;
            Intrinsics.g(uri);
            com.kakao.talk.db.model.chatlog.c chatLog2 = getChatLog();
            String supplement = chatLog2 != null ? chatLog2.getSupplement() : null;
            com.kakao.talk.db.model.chatlog.c chatLog3 = getChatLog();
            return fVar.A(uri, supplement, chatLog3 != null ? chatLog3.getChatRefererType() : null, getContext(), map);
        }
        Uri uri3 = Uri.parse(execUrl);
        Intrinsics.i(uri3, "parse(...)");
        if (!Dr.c.a(uri3, getContext(), map, true, a.c.a)) {
            if (s.Y(execUrl, "intent://", false, 2, (Object) null)) {
                try {
                    uri2 = Intent.parseUri(execUrl, 1);
                } catch (Exception unused) {
                }
            } else {
                uri2 = (s.Y(execUrl, "http", false, 2, (Object) null) || s.Y(execUrl, "https", false, 2, (Object) null)) ? IntentUtils.F(getContext(), execUrl, O3.C(s()), "cl") : new Intent("android.intent.action.VIEW", Uri.parse(execUrl));
            }
            if (uri2 != null) {
                uri2.addFlags(Op.c.SECRET_CHAT_TYPE);
                try {
                    getContext().startActivity(uri2);
                    return true;
                } catch (ActivityNotFoundException unused2) {
                }
            }
            return false;
        }
        gf.f fVar2 = gf.f.a;
        com.kakao.talk.db.model.chatlog.c chatLog4 = getChatLog();
        String supplement2 = chatLog4 != null ? chatLog4.getSupplement() : null;
        com.kakao.talk.db.model.chatlog.c chatLog5 = getChatLog();
        Op.a chatRefererType = chatLog5 != null ? chatLog5.getChatRefererType() : null;
        Uri uri4 = Uri.parse(execUrl);
        Intrinsics.i(uri4, "parse(...)");
        fVar2.G(supplement2, chatRefererType, uri4);
        return true;
    }

    @Override // ry0.AbstractC0820f
    public void n(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.addView(getInflater().inflate(2131558847, layout, false));
        this.thumbnailLayout = (ViewGroup) layout.findViewById(2131367139);
        this.ctTitle = (LinearLayout) layout.findViewById(2131362044);
        this.txtTitle = (TextView) layout.findViewById(2131362051);
        this.txtDesc = (TextView) layout.findViewById(2131362047);
        this.buttonContainer = (ViewGroup) layout.findViewById(2131362533);
        Xm.a aVar = this.thumbnailListLayout;
        LayoutInflater inflater = getInflater();
        ViewGroup viewGroup = this.thumbnailLayout;
        if (viewGroup == null) {
            Intrinsics.B("thumbnailLayout");
            viewGroup = null;
        }
        aVar.a(inflater, viewGroup);
    }

    public final void n0(PlusLink link, String clickPos) {
        String lca = link.getLca();
        Pair pair = null;
        if (lca != null && !StringsKt__StringsKt.z0(lca)) {
            pair = new Pair(link.getLca(), Boolean.FALSE);
        }
        if (pair != null) {
            m0((String) pair.g(), ((Boolean) pair.h()).booleanValue());
            if (clickPos != null) {
                String str = (String) pair.g();
                if (str == null) {
                    str = "";
                }
                G(str, clickPos);
            }
        }
    }

    public final void o0(PlusLink link, String clickPos) {
        b bVar = new b(link);
        com.kakao.talk.model.kakaolink.a aVar = com.kakao.talk.model.kakaolink.a.a;
        Context context = getContext();
        Intrinsics.h(context, "null cannot be cast to non-null type android.app.Activity");
        aVar.p(bVar, (Activity) context, s(), getChatLog(), (String) null, p().getServiceId());
        if (clickPos != null) {
            String url = bVar.getUrl();
            if (url == null) {
                url = "";
            }
            G(url, clickPos);
        }
    }

    public final void p0() {
        Button button;
        List<ButtonItem> listL = f0().l(p());
        List<ButtonItem> list = listL;
        ViewGroup viewGroup = null;
        if (list == null || list.isEmpty()) {
            ViewGroup viewGroup2 = this.buttonContainer;
            if (viewGroup2 == null) {
                Intrinsics.B("buttonContainer");
            } else {
                viewGroup = viewGroup2;
            }
            s50.h.e(viewGroup);
            return;
        }
        ViewGroup viewGroup3 = this.buttonContainer;
        if (viewGroup3 == null) {
            Intrinsics.B("buttonContainer");
            viewGroup3 = null;
        }
        s50.h.o(viewGroup3);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ViewGroup viewGroup4 = this.buttonContainer;
            if (viewGroup4 == null) {
                Intrinsics.B("buttonContainer");
                viewGroup4 = null;
            }
            View childAt = viewGroup4.getChildAt(i);
            Intrinsics.h(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
            LinearLayout linearLayout = (LinearLayout) childAt;
            ButtonItem buttonItem = listL.get(i);
            ImageView imageView = (ImageView) linearLayout.findViewById(2131364182);
            TextView textView = (TextView) linearLayout.findViewById(2131362514);
            Button button2 = buttonItem.getButton();
            if (button2 != null) {
                Boolean highlight = button2.getHighlight();
                boolean zBooleanValue = highlight != null ? highlight.booleanValue() : false;
                String icon = button2.getIcon();
                if (icon == null || StringsKt__StringsKt.z0(icon) || button2.k()) {
                    button = button2;
                    if (imageView != null) {
                        s50.h.e(imageView);
                    }
                } else {
                    yK.e eVarG0 = g0();
                    Button button3 = buttonItem.getButton();
                    button = button2;
                    yK.e.u(eVarG0, button3 != null ? button3.getIcon() : null, imageView, (yK.d) null, 4, (Object) null);
                }
                textView.setMaxLines(1);
                textView.setText(buttonItem.c());
                if (button.k()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" " + getContext().getResources().getString(2132024248));
                    Drawable drawable = D2.b.getDrawable(getContext(), 2131231694);
                    if (drawable != null) {
                        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        spannableStringBuilder.setSpan(new CenterImageSpan(getContext(), drawable), 0, 1, 33);
                    }
                    textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
                    J(linearLayout, button);
                    zBooleanValue = true;
                } else {
                    O(linearLayout, buttonItem.getLink());
                }
                linearLayout.setBackgroundResource(zBooleanValue ? 2131235511 : 2131232176);
                P40.a aVar = P40.a.a;
                Intrinsics.g(textView);
                P40.a.p(aVar, textView, (String) null, 2, (Object) null);
            }
        }
    }

    public final void q0(TextView textView, CharSequence text, TextAttribute textAttribute) {
        com.kakao.talk.util.h hVar = com.kakao.talk.util.h.a;
        if (text == null) {
            text = "";
        }
        com.kakao.talk.util.h.g(hVar, textView, text, true, 1.0f, s(), getChatLog(), textAttribute, false, EnumC2825b.GCM_TAG_BITS_LENGTH, (Object) null);
    }

    public final void r0(View view, final PlusLink link) {
        if (view != null) {
            view.setOnClickListener(new KLinkify.d(new View.OnClickListener() { // from class: Pm.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    e.s0(link, this, view2);
                }
            }));
        }
        if (view != null) {
            view.setOnLongClickListener(getLongClickListener());
        }
    }

    public final void t0() {
        TextItem.TitleDesc titleDesc;
        TextItem.TitleDesc titleDesc2;
        TextItem.TitleDesc titleDesc3;
        TextItem.TitleDesc titleDesc4;
        TextItem textItem = f0().getTextItem();
        LinearLayout linearLayout = null;
        String strC = textItem != null ? textItem.c() : null;
        float fA = com.kakao.talk.activity.setting.e.Companion.a();
        TextView textView = this.txtTitle;
        if (textView == null) {
            Intrinsics.B("txtTitle");
            textView = null;
        }
        textView.setTextSize(fA);
        TextView textView2 = this.txtTitle;
        if (textView2 == null) {
            Intrinsics.B("txtTitle");
            textView2 = null;
        }
        o(textView2);
        TextView textView3 = this.txtDesc;
        if (textView3 == null) {
            Intrinsics.B("txtDesc");
            textView3 = null;
        }
        o(textView3);
        TextView textView4 = this.txtTitle;
        if (textView4 == null) {
            Intrinsics.B("txtTitle");
            textView4 = null;
        }
        q0(textView4, strC, (textItem == null || (titleDesc4 = textItem.getTitleDesc()) == null) ? null : titleDesc4.getTitleAttr());
        TextView textView5 = this.txtTitle;
        if (textView5 == null) {
            Intrinsics.B("txtTitle");
            textView5 = null;
        }
        Wm.b.d(textView5, (textItem == null || (titleDesc3 = textItem.getTitleDesc()) == null) ? null : titleDesc3.getTitleAttr());
        String strB = textItem != null ? textItem.b() : null;
        if (strB == null || strB.length() == 0) {
            TextView textView6 = this.txtDesc;
            if (textView6 == null) {
                Intrinsics.B("txtDesc");
                textView6 = null;
            }
            s50.h.e(textView6);
        } else {
            TextView textView7 = this.txtDesc;
            if (textView7 == null) {
                Intrinsics.B("txtDesc");
                textView7 = null;
            }
            s50.h.o(textView7);
            float f = fA - 1;
            TextView textView8 = this.txtDesc;
            if (textView8 == null) {
                Intrinsics.B("txtDesc");
                textView8 = null;
            }
            textView8.setTextSize(f);
            TextView textView9 = this.txtDesc;
            if (textView9 == null) {
                Intrinsics.B("txtDesc");
                textView9 = null;
            }
            q0(textView9, strB, (textItem == null || (titleDesc2 = textItem.getTitleDesc()) == null) ? null : titleDesc2.getDescAttr());
            TextView textView10 = this.txtDesc;
            if (textView10 == null) {
                Intrinsics.B("txtDesc");
                textView10 = null;
            }
            Wm.b.d(textView10, (textItem == null || (titleDesc = textItem.getTitleDesc()) == null) ? null : titleDesc.getDescAttr());
        }
        BigTextItem bigTextItem = f0().getBigTextItem();
        if (bigTextItem == null) {
            LinearLayout linearLayout2 = this.ctTitle;
            if (linearLayout2 == null) {
                Intrinsics.B("ctTitle");
            } else {
                linearLayout = linearLayout2;
            }
            s50.h.e(linearLayout);
            Unit unit = Unit.a;
            return;
        }
        LinearLayout linearLayout3 = this.ctTitle;
        if (linearLayout3 == null) {
            Intrinsics.B("ctTitle");
            linearLayout3 = null;
        }
        TextView textView11 = (TextView) linearLayout3.findViewById(2131362046);
        TextView textView12 = (TextView) linearLayout3.findViewById(2131362045);
        o(textView11);
        o(textView12);
        String strB2 = bigTextItem.b();
        if (strB2 == null || strB2.length() == 0) {
            s50.h.e(linearLayout3);
            return;
        }
        s50.h.o(linearLayout3);
        Intrinsics.g(textView11);
        Wm.b.a(textView11, true);
        textView11.setText(bigTextItem.b());
        BigTextItem.TitleDesc titleDesc5 = bigTextItem.getTitleDesc();
        Wm.b.d(textView11, titleDesc5 != null ? titleDesc5.getTitleAttr() : null);
        String strA = bigTextItem.a();
        if (strA == null || strA.length() == 0) {
            if (textView12 != null) {
                s50.h.e(textView12);
            }
        } else {
            textView12.setText(bigTextItem.a());
            Intrinsics.g(textView12);
            s50.h.o(textView12);
            BigTextItem.TitleDesc titleDesc6 = bigTextItem.getTitleDesc();
            Wm.b.d(textView12, titleDesc6 != null ? titleDesc6.getDescAttr() : null);
        }
    }

    public final void u0() {
        ImageView imageView = null;
        if (p().getAlmh() == null) {
            TextView textView = this.headerTitle;
            if (textView == null) {
                Intrinsics.B("headerTitle");
                textView = null;
            }
            textView.setText(getContext().getResources().getString(2132020027));
            TextView textView2 = this.headerTitle;
            if (textView2 == null) {
                Intrinsics.B("headerTitle");
                textView2 = null;
            }
            textView2.setTextColor(D2.b.getColor(getContext(), 2131099892));
            RecyclingImageView recyclingImageView = this.headerBackground;
            if (recyclingImageView == null) {
                Intrinsics.B("headerBackground");
                recyclingImageView = null;
            }
            recyclingImageView.setImageDrawable(new ColorDrawable(D2.b.getColor(getContext(), 2131099869)));
            ImageView imageView2 = this.headerBackground;
            if (imageView2 == null) {
                Intrinsics.B("headerBackground");
                imageView2 = null;
            }
            imageView2.setImageTintList(null);
            return;
        }
        AlimtalkHeader almh = p().getAlmh();
        if (almh != null) {
            String strB = almh.b();
            if (strB != null) {
                TextView textView3 = this.headerTitle;
                if (textView3 == null) {
                    Intrinsics.B("headerTitle");
                    textView3 = null;
                }
                textView3.setText(strB);
            }
            try {
                String strC = almh.c();
                if (strC != null) {
                    TextView textView4 = this.headerTitle;
                    if (textView4 == null) {
                        Intrinsics.B("headerTitle");
                        textView4 = null;
                    }
                    textView4.setTextColor(Color.parseColor(strC));
                }
                String strA = almh.a();
                if (strA != null) {
                    ImageView imageView3 = this.headerBackground;
                    if (imageView3 == null) {
                        Intrinsics.B("headerBackground");
                    } else {
                        imageView = imageView3;
                    }
                    imageView.setImageTintList(ColorStateList.valueOf(Color.parseColor(strA)));
                    Unit unit = Unit.a;
                }
            } catch (Exception unused) {
                Unit unit2 = Unit.a;
            }
        }
    }

    public final void v0(ViewGroup layout) {
        this.thumbnailListLayout.k(new c());
        this.thumbnailListLayout.e(layout, this);
    }
}
