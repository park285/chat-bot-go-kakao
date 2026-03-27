package rn;

import Dr.a;
import IZ.a0;
import an.C1586h;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.SearchResultButton;
import com.kakao.talk.bubble.sharp.model.SearchResultFooter;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import com.kakao.talk.imagekiller.e;
import com.kakao.talk.imagekiller.h;
import com.kakao.talk.imagekiller.j;
import eA.C1938i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;
import ry0.C2730t;

/* JADX INFO: compiled from: SearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 `2\u00020\u0001:\u0002smB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u001a\u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ?\u0010$\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000fH\u0004¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0(H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010+\u001a\u00020\fH\u0004¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b2\u00101J\u0017\u00105\u001a\u00020\u00192\u0006\u00104\u001a\u000203H&¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00192\u0006\u00104\u001a\u000203H&¢\u0006\u0004\b7\u00106J\u0019\u0010:\u001a\u00020\u00112\b\u00109\u001a\u0004\u0018\u000108H\u0004¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00112\b\u0010<\u001a\u0004\u0018\u0001082\u0006\u00104\u001a\u000203¢\u0006\u0004\b=\u0010>J)\u0010A\u001a\u00020\u00192\b\u00109\u001a\u0004\u0018\u0001082\u0006\u0010?\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u0011H\u0004¢\u0006\u0004\bA\u0010BJ3\u0010E\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020C2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0(H\u0004¢\u0006\u0004\bE\u0010FJ?\u0010G\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0014\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010(¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\bI\u0010JJK\u0010O\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010M\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\nH\u0004¢\u0006\u0004\bO\u0010PJ'\u0010Q\u001a\u00020\u00192\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\fH\u0004¢\u0006\u0004\bQ\u0010RJG\u0010U\u001a\u00020\u00192\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010M\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u000e\u0010T\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010SH\u0004¢\u0006\u0004\bU\u0010VJS\u0010Y\u001a\u00020\u00192\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\b\b\u0002\u0010X\u001a\u00020W2\u0010\b\u0002\u0010T\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010SH\u0005¢\u0006\u0004\bY\u0010ZJ'\u0010M\u001a\u00020[2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\fH\u0014¢\u0006\u0004\bM\u0010\\J\u0017\u0010]\u001a\u00020[2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b]\u0010^J\u001f\u0010`\u001a\u00020\u00192\u0006\u00109\u001a\u0002082\u0006\u0010_\u001a\u00020\nH\u0014¢\u0006\u0004\b`\u0010aJ3\u0010c\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010b\u001a\u00020\u00162\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0(H\u0004¢\u0006\u0004\bc\u0010dJ\u0015\u0010f\u001a\u00020\u00192\u0006\u0010e\u001a\u00020\f¢\u0006\u0004\bf\u0010gJ\u001f\u0010k\u001a\u00020\u00192\u0006\u0010i\u001a\u00020h2\b\u0010\u0007\u001a\u0004\u0018\u00010j¢\u0006\u0004\bk\u0010lR\"\u0010\u0003\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010\u0005\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010JR(\u0010\u0085\u0001\u001a\u00020~8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R&\u0010\u0089\u0001\u001a\u00020\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0004\b=\u0010G\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0005\b\u0088\u0001\u0010gR(\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bA\u0010\u008a\u0001\u001a\u0005\b\u008b\u0001\u0010'\"\u0005\b\u008c\u0001\u00101R(\u0010\u0091\u0001\u001a\u0014\u0012\u0004\u0012\u00020\n0\u008e\u0001j\t\u0012\u0004\u0012\u00020\n`\u008f\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010\u0090\u0001R+\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bM\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R+\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b:\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001¨\u0006 \u0001"}, d2 = {"Lrn/t;", "", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "attachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/View;", "view", "", "s", "(Landroid/view/View;)I", "", "execUrl", "", "E", "(Ljava/lang/String;)Z", "Landroid/widget/TextView;", "button", "Lcom/kakao/talk/bubble/sharp/model/SearchResultButton;", "searchResultButton", "metaString", "", "L", "(Landroid/widget/TextView;Lcom/kakao/talk/bubble/sharp/model/SearchResultButton;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "logoUrl", "Landroid/widget/ImageView;", "logoView", "width", "height", "failImageResId", "w", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;III)V", "t", "()Ljava/lang/String;", "", "p", "()Ljava/util/Map;", "index", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody;", "n", "(I)Lcom/kakao/talk/bubble/sharp/model/SearchResultBody;", "jumpUrl", "v", "(Ljava/lang/String;)V", "u", "Landroid/view/ViewGroup;", "layout", "g", "(Landroid/view/ViewGroup;)V", "R", "Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;", "footer", "i", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;)Z", "footerData", "e", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;Landroid/view/ViewGroup;)Z", "footerView", "moreButton", "f", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;Landroid/view/View;Z)V", "Lqn/a;", "trackerMetaMap", "H", "(Landroid/view/View;Lqn/a;Ljava/util/Map;)V", "I", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Q", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "thumbnailUrl", "thumbnail", "h", "dummy", "C", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;IIILandroid/view/View;)V", "x", "(Ljava/lang/String;Landroid/widget/ImageView;I)V", "LIZ/a0$d;", "resultListener", "y", "(Ljava/lang/String;Landroid/widget/ImageView;IIILIZ/a0$d;)V", "Landroid/widget/ImageView$ScaleType;", "scaleType", "z", "(Ljava/lang/String;Landroid/widget/ImageView;IIILandroid/widget/ImageView$ScaleType;LIZ/a0$d;)V", "", "(Landroid/content/Context;II)[I", "o", "(Landroid/content/Context;)[I", "rootView", "j", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultFooter;Landroid/view/View;)V", "footerButton", "K", "(Landroid/view/View;Lcom/kakao/talk/bubble/sharp/model/SearchResultButton;Ljava/util/Map;)V", "resId", "M", "(I)V", "Lhp/t;", "chatRoom", "Lcom/kakao/talk/db/model/chatlog/v;", "F", "(Lhp/t;Lcom/kakao/talk/db/model/chatlog/v;)V", "a", "Landroid/app/Activity;", "k", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "b", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "l", "()Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "setAttachment", "(Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;)V", "c", "Lcom/kakao/talk/db/model/chatlog/c;", "m", "()Lcom/kakao/talk/db/model/chatlog/c;", "setChatLog", "Landroid/view/LayoutInflater;", "d", "Landroid/view/LayoutInflater;", "q", "()Landroid/view/LayoutInflater;", "setInflater", "(Landroid/view/LayoutInflater;)V", "inflater", "r", "()I", "setMaxWidthOfImageInSearchChatBubble", "maxWidthOfImageInSearchChatBubble", "Ljava/lang/String;", "getTopUrl", "P", "topUrl", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "clickableViewList", "Landroid/view/View$OnLongClickListener;", "Landroid/view/View$OnLongClickListener;", "getOnLongClickListener", "()Landroid/view/View$OnLongClickListener;", "O", "(Landroid/view/View$OnLongClickListener;)V", "onLongClickListener", "Lrn/t$b;", "Lrn/t$b;", "getOnLinkClickListener", "()Lrn/t$b;", "N", "(Lrn/t$b;)V", "onLinkClickListener", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class t {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int k = 8;
    public static com.kakao.talk.imagekiller.h l;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Activity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ShareMessageAttachment attachment;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public com.kakao.talk.db.model.chatlog.c chatLog;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public LayoutInflater inflater;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int maxWidthOfImageInSearchChatBubble;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String topUrl;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ArrayList<View> clickableViewList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public View.OnLongClickListener onLongClickListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public b onLinkClickListener;

    /* JADX INFO: renamed from: rn.t$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SearchViewItem.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lrn/t$a;", "", "<init>", "()V", "Lcom/kakao/talk/imagekiller/h;", "imageHttpWorker", "Lcom/kakao/talk/imagekiller/h;", "a", "()Lcom/kakao/talk/imagekiller/h;", "setImageHttpWorker", "(Lcom/kakao/talk/imagekiller/h;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.kakao.talk.imagekiller.h a() {
            return t.l;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: SearchViewItem.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lrn/t$b;", "", "", "url", "pos", "", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
        void a(String url, String pos);
    }

    static {
        com.kakao.talk.imagekiller.h hVar = new com.kakao.talk.imagekiller.h(App.I.a());
        hVar.v(com.kakao.talk.imagekiller.e.i(e.b.Thumbnail));
        hVar.F(Bitmap.Config.RGB_565);
        hVar.z(2131231641);
        hVar.w(false);
        hVar.y(0);
        l = hVar;
    }

    public t(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "attachment");
        this.activity = activity;
        this.attachment = shareMessageAttachment;
        this.chatLog = cVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity);
        Intrinsics.i(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
        this.maxWidthOfImageInSearchChatBubble = this.activity.getResources().getDimensionPixelSize(2131165350);
        this.clickableViewList = new ArrayList<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void A(t tVar, String str, ImageView imageView, int i, int i2, int i3, ImageView.ScaleType scaleType, a0.d dVar, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadThumbnail");
        }
        if ((i4 & 32) != 0) {
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        tVar.z(str, imageView, i, i2, i3, scaleType, (i4 & 64) != 0 ? null : dVar);
    }

    public static final void B(int i, ImageView.ScaleType scaleType, a0.d dVar, String str, ImageView imageView, boolean z, h.a aVar) {
        if (!z) {
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(i);
        } else {
            imageView.setScaleType(scaleType);
            if (dVar != null) {
                dVar.onResult(str);
            }
        }
    }

    public static /* synthetic */ void D(t tVar, Context context, String str, ImageView imageView, int i, int i2, int i3, View view, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadThumbnailFillWidthDynamicSize");
        }
        tVar.C(context, str, imageView, i, i2, i3, (i4 & 64) != 0 ? null : view);
    }

    public static final void G(t tVar, com.kakao.talk.db.model.chatlog.v vVar) {
        com.kakao.talk.db.model.chatlog.d.a.k2(vVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035 A[PHI: r5
      0x0035: PHI (r5v9 java.lang.String) = (r5v8 java.lang.String), (r5v11 java.lang.String) binds: [B:22:0x0063, B:18:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void J(java.lang.String r2, rn.t r3, java.lang.String r4, java.util.Map r5, android.view.View r6) throws kotlin.NoWhenBranchMatchedException {
        /*
            boolean r0 = r3.E(r2)
            if (r0 != 0) goto L26
            if (r4 == 0) goto L14
            boolean r0 = kotlin.text.StringsKt__StringsKt.z0(r4)
            if (r0 == 0) goto Lf
            goto L14
        Lf:
            r3.u(r4)
            r2 = r4
            goto L26
        L14:
            java.lang.String r4 = r3.topUrl
            if (r4 == 0) goto L26
            boolean r4 = kotlin.text.StringsKt__StringsKt.z0(r4)
            if (r4 == 0) goto L1f
            goto L26
        L1f:
            java.lang.String r2 = r3.topUrl
            r3.u(r2)
            java.lang.String r2 = r3.topUrl
        L26:
            java.lang.String r4 = ""
            java.lang.String r0 = "t"
            if (r5 == 0) goto L37
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L35
            goto L65
        L35:
            r4 = r5
            goto L65
        L37:
            kotlin.jvm.internal.Intrinsics.g(r6)
            int r5 = r3.s(r6)
            int r5 = r5 + 1
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r1 = "r"
            r6.append(r1)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            kotlin.Pair r5 = kotlin.TuplesKt.a(r0, r5)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r5}
            java.util.HashMap r5 = kotlin.collections.w.l(r5)
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L35
        L65:
            rn.t$b r3 = r3.onLinkClickListener
            if (r3 == 0) goto L6c
            r3.a(r2, r4)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rn.t.J(java.lang.String, rn.t, java.lang.String, java.util.Map, android.view.View):void");
    }

    public final void C(Context context, String thumbnailUrl, ImageView thumbnail, int w, int h, int failImageResId, View dummy) {
        Intrinsics.j(context, "context");
        Intrinsics.j(thumbnailUrl, "thumbnailUrl");
        Intrinsics.j(thumbnail, "thumbnail");
        int[] iArrO = (w == 0 || h == 0) ? o(context) : h(context, w, h);
        ViewGroup.LayoutParams layoutParams = thumbnail.getLayoutParams();
        layoutParams.width = iArrO[0];
        layoutParams.height = iArrO[1];
        A(this, thumbnailUrl, thumbnail, w, h, failImageResId, null, null, 96, null);
    }

    public final boolean E(String execUrl) {
        HashMap map;
        String string;
        if (execUrl != null && execUrl.length() != 0) {
            Uri uri = Uri.parse(execUrl);
            Intent uri2 = null;
            if (this instanceof o) {
                map = new HashMap();
                com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
                if (cVar == null || (string = Long.valueOf(cVar.getChatRoomId()).toString()) == null) {
                    string = "";
                }
                map.put("chatRoomId", string);
            } else {
                map = null;
            }
            Intrinsics.g(uri);
            if (Dr.c.a(uri, this.activity, map, true, a.c.a)) {
                return true;
            }
            if (iy0.s.Y(execUrl, "intent://", false, 2, (Object) null)) {
                try {
                    uri2 = Intent.parseUri(execUrl, 1);
                } catch (Exception unused) {
                }
            } else {
                uri2 = new Intent("android.intent.action.VIEW", uri);
            }
            if (uri2 != null) {
                uri2.setFlags(Op.c.SECRET_CHAT_TYPE);
                try {
                    this.activity.startActivity(uri2);
                    return true;
                } catch (ActivityNotFoundException unused2) {
                }
            }
        }
        return false;
    }

    public final void F(C2730t chatRoom, final com.kakao.talk.db.model.chatlog.v chatLog) {
        Intrinsics.j(chatRoom, "chatRoom");
        if (chatLog == null) {
            return;
        }
        try {
            JSONObject jSONObjectK = chatLog.v.k();
            if (jSONObjectK.has("sendSearchLog") && jSONObjectK.getBoolean("sendSearchLog")) {
                return;
            }
            jSONObjectK.put("sendSearchLog", true);
            chatLog.v.B0(jSONObjectK.toString());
            C1586h.a.d(chatRoom, chatLog, new Runnable() { // from class: rn.q
                @Override // java.lang.Runnable
                public final void run() {
                    t.G(this.C, chatLog);
                }
            });
        } catch (Exception unused) {
        }
    }

    public final void H(View view, qn.a button, Map<String, String> trackerMetaMap) {
        Intrinsics.j(view, "view");
        Intrinsics.j(button, "button");
        Intrinsics.j(trackerMetaMap, "trackerMetaMap");
        I(view, button.getLink(), button.getLinkCustomAndroid(), trackerMetaMap);
    }

    public final void I(View view, final String jumpUrl, final String execUrl, final Map<String, String> trackerMetaMap) {
        Intrinsics.j(view, "view");
        view.setOnClickListener(new View.OnClickListener() { // from class: rn.s
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws NoWhenBranchMatchedException {
                t.J(execUrl, this, jumpUrl, trackerMetaMap, view2);
            }
        });
        view.setOnLongClickListener(this.onLongClickListener);
        this.clickableViewList.add(view);
    }

    public final void K(View button, SearchResultButton footerButton, Map<String, String> trackerMetaMap) {
        t tVar;
        Intrinsics.j(button, "button");
        Intrinsics.j(footerButton, "footerButton");
        Intrinsics.j(trackerMetaMap, "trackerMetaMap");
        String title = footerButton.getTitle();
        TextView textView = (TextView) button.findViewById(2131362546);
        textView.setText(title);
        String imageUrl = footerButton.getImageUrl();
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.h(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        if (imageUrl == null || imageUrl.length() <= 0) {
            tVar = this;
            layoutParams2.leftMargin = (int) (Resources.getSystem().getDisplayMetrics().density * 0.0f);
        } else {
            ImageView imageView = (ImageView) button.findViewById(2131362532);
            Activity activity = this.activity;
            Intrinsics.g(imageView);
            tVar = this;
            tVar.w(activity, imageUrl, imageView, footerButton.getWidth(), footerButton.getHeight(), 0);
            layoutParams2.leftMargin = (int) (Resources.getSystem().getDisplayMetrics().density * 3.0f);
        }
        textView.setLayoutParams(layoutParams2);
        tVar.I(button, footerButton.getLink(), footerButton.getLinkCustomAndroid(), trackerMetaMap);
    }

    public final void L(TextView button, SearchResultButton searchResultButton, String metaString) {
        if (button == null) {
            return;
        }
        button.setVisibility(0);
        button.setText(searchResultButton.getTitle());
        String linkCustomAndroid = searchResultButton.getLinkCustomAndroid();
        String link = searchResultButton.getLink();
        HashMap map = new HashMap();
        map.put("t", metaString);
        I(button, link, linkCustomAndroid, map);
    }

    public final void M(int resId) {
        l.z(resId);
    }

    public final void N(b bVar) {
        this.onLinkClickListener = bVar;
    }

    public final void O(View.OnLongClickListener onLongClickListener) {
        this.onLongClickListener = onLongClickListener;
    }

    public final void P(String str) {
        this.topUrl = str;
    }

    public final void Q(com.kakao.talk.db.model.chatlog.c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        com.kakao.talk.db.model.chatlog.d.a.a2(chatLog);
    }

    public abstract void R(ViewGroup layout);

    public final boolean e(SearchResultFooter footerData, ViewGroup layout) {
        View viewInflate;
        Intrinsics.j(layout, "layout");
        if (!i(footerData)) {
            return false;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.activity);
        Intrinsics.g(footerData);
        if (footerData.e()) {
            viewInflate = layoutInflaterFrom.inflate(2131559168, layout, false);
            f(footerData, viewInflate, true);
        } else {
            viewInflate = layoutInflaterFrom.inflate(2131559167, layout, false);
            f(footerData, viewInflate, false);
        }
        layout.addView(viewInflate);
        return true;
    }

    public final void f(SearchResultFooter footer, View footerView, boolean moreButton) {
        List<SearchResultButton> listD;
        Intrinsics.j(footerView, "footerView");
        if (footer == null || (listD = footer.d()) == null || listD.isEmpty()) {
            return;
        }
        TextView textView = (TextView) footerView.findViewById(2131363678);
        TextView textView2 = (TextView) footerView.findViewById(2131366395);
        List<SearchResultButton> listD2 = footer.d();
        Intrinsics.g(listD2);
        IntIterator it = CollectionsKt.getIndices(listD2).iterator();
        while (it.hasNext()) {
            int iA = it.a();
            SearchResultButton searchResultButton = listD2.get(iA);
            if (iA == 0) {
                L(textView, searchResultButton, moreButton ? "m" : "b1");
                if (!moreButton) {
                    if (listD2.size() == 1) {
                        textView.setBackgroundResource(2131235499);
                    } else {
                        textView.setBackgroundResource(2131235497);
                    }
                }
            }
            if (moreButton) {
                textView.setContentDescription(textView.getText().toString());
                P40.a aVar = P40.a.a;
                Intrinsics.g(textView);
                P40.a.p(aVar, textView, (String) null, 2, (Object) null);
            } else if (iA == 1) {
                L(textView2, searchResultButton, "b2");
            }
        }
        if (listD2.size() >= 2) {
            footerView.findViewById(2131363264).setVisibility(0);
        }
    }

    public abstract void g(ViewGroup layout);

    public int[] h(Context context, int width, int height) {
        Intrinsics.j(context, "context");
        int i = o(context)[0];
        return new int[]{i, (int) (i * (height / width))};
    }

    public final boolean i(SearchResultFooter footer) {
        List<SearchResultButton> listD;
        return (footer == null || (listD = footer.d()) == null || listD.isEmpty() || (this instanceof rn.b)) ? false : true;
    }

    public void j(SearchResultFooter footer, View rootView) {
        Intrinsics.j(footer, "footer");
        Intrinsics.j(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(2131362996);
        viewFindViewById.setVisibility(8);
        List<SearchResultButton> listD = footer.d();
        if (listD == null || listD.isEmpty()) {
            return;
        }
        SearchResultButton searchResultButton = listD.get(0);
        viewFindViewById.setVisibility(0);
        K(viewFindViewById, searchResultButton, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "b1")}));
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Activity getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final ShareMessageAttachment getAttachment() {
        return this.attachment;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final com.kakao.talk.db.model.chatlog.c getChatLog() {
        return this.chatLog;
    }

    public final SearchResultBody n(int index) {
        List<SearchResultBody> listD = this.attachment.d();
        if (listD != null) {
            return listD.get(index);
        }
        return null;
    }

    public int[] o(Context context) {
        Intrinsics.j(context, "context");
        return new int[]{this.maxWidthOfImageInSearchChatBubble, context.getResources().getDimensionPixelSize(2131167210)};
    }

    public Map<String, String> p() {
        return kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "k")});
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final LayoutInflater getInflater() {
        return this.inflater;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getMaxWidthOfImageInSearchChatBubble() {
        return this.maxWidthOfImageInSearchChatBubble;
    }

    public final int s(View view) {
        IntIterator it = CollectionsKt.getIndices(this.clickableViewList).iterator();
        while (it.hasNext()) {
            int iA = it.a();
            View view2 = this.clickableViewList.get(iA);
            Intrinsics.i(view2, "get(...)");
            if (view2 == view) {
                return iA;
            }
        }
        return 0;
    }

    public final String t() {
        SearchResultBody searchResultBody;
        String title;
        List<SearchResultBody> listD = this.attachment.d();
        return (listD == null || (searchResultBody = listD.get(0)) == null || (title = searchResultBody.getTitle()) == null) ? "" : title;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void u(String jumpUrl) throws NoWhenBranchMatchedException {
        if (Bh.f.R.a(jumpUrl)) {
            Tp.a.a.b(new C1938i(28, jumpUrl));
        } else {
            if (sP.v.a.I(jumpUrl)) {
                Tp.a.a.b(new C1938i(29, new Object[]{jumpUrl, -1L}));
                return;
            }
            Uri uri = Uri.parse(jumpUrl);
            Intrinsics.i(uri, "parse(...)");
            Dr.c.a(uri, this.activity, wm.a.a.c("talk_chatroom_msg"), true, a.b.a);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void v(String jumpUrl) throws NoWhenBranchMatchedException {
        Intrinsics.j(jumpUrl, "jumpUrl");
        u(jumpUrl);
        b bVar = this.onLinkClickListener;
        if (bVar != null) {
            String str = p().get("t");
            if (str == null) {
                str = "";
            }
            bVar.a(jumpUrl, str);
        }
    }

    public final void w(Context context, String logoUrl, ImageView logoView, int width, int height, int failImageResId) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131167215);
        int[] iArr = {(int) (dimensionPixelSize * (width / height)), dimensionPixelSize};
        logoView.getLayoutParams().width = iArr[0];
        logoView.getLayoutParams().height = iArr[1];
        A(this, logoUrl, logoView, width, height, failImageResId, null, null, 96, null);
    }

    public final void x(String thumbnailUrl, ImageView thumbnail, int failImageResId) {
        Intrinsics.j(thumbnailUrl, "thumbnailUrl");
        Intrinsics.j(thumbnail, "thumbnail");
        z(thumbnailUrl, thumbnail, 0, 0, failImageResId, ImageView.ScaleType.CENTER_CROP, null);
    }

    public final void y(String thumbnailUrl, ImageView thumbnail, int w, int h, int failImageResId, a0.d<String> resultListener) {
        Intrinsics.j(thumbnailUrl, "thumbnailUrl");
        Intrinsics.j(thumbnail, "thumbnail");
        z(thumbnailUrl, thumbnail, w, h, failImageResId, ImageView.ScaleType.CENTER_CROP, resultListener);
    }

    @JvmOverloads
    public final void z(final String thumbnailUrl, ImageView thumbnail, int width, int height, final int failImageResId, final ImageView.ScaleType scaleType, final a0.d<String> resultListener) {
        Intrinsics.j(thumbnailUrl, "thumbnailUrl");
        Intrinsics.j(thumbnail, "thumbnail");
        Intrinsics.j(scaleType, "scaleType");
        h.a aVar = new h.a(thumbnailUrl);
        int i = this.maxWidthOfImageInSearchChatBubble;
        if (width >= i) {
            aVar.u(i);
            aVar.s((int) (height * (i / width)));
        }
        l.p(aVar, thumbnail, new j.g() { // from class: rn.r
            public final void b0(ImageView imageView, boolean z, Object obj) {
                t.B(failImageResId, scaleType, resultListener, thumbnailUrl, imageView, z, (h.a) obj);
            }
        });
    }
}
