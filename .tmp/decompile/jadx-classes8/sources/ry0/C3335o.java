package ry0;

import Bh.f;
import Gh.A;
import W40.d;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.module.openlink.contract.OpenLinkModuleFacade;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.util.h;
import com.kakao.talk.util.i;
import eA.C1938i;
import iy0.s;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import jp.C2844b;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import lM.a;
import mf.O3;
import ry0.C2730t;
import ry0.EnumC1925a;
import yM.t;

/* JADX INFO: renamed from: yn.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UniversalScrapLinkProcessor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J/\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ/\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0016J'\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#J=\u0010'\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lyn/o;", "Lyn/b;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lhp/t;", "chatRoom", "", "url", "Landroid/net/Uri;", "uri", "sid", "", "g", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;)Z", "auth", "h", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Z)Z", "M", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Landroid/net/Uri;)Z", "O", "Q", "J", "(Landroid/net/Uri;)Z", "G", "F", "H", "(Landroid/content/Context;Lhp/t;Landroid/net/Uri;)Z", "I", "Ljava/util/regex/Pattern;", "pattern", "S", "(Ljava/util/regex/Pattern;Landroid/net/Uri;)Z", "Lkotlin/Function0;", "", "handleAction", "K", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Landroid/net/Uri;Lkotlin/jvm/functions/Function0;)V", "T", "(Landroid/content/Context;Landroid/net/Uri;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3335o extends AbstractC3318b {
    public static final Unit L(Function0 function0) {
        function0.invoke();
        return Unit.a;
    }

    public static final Unit N(Context context, Uri uri, C2730t c2730t) {
        OpenLinkModuleFacade openLinkModuleFacadeM = t.M();
        String string = uri.toString();
        Intrinsics.i(string, "toString(...)");
        openLinkModuleFacadeM.startConnectionOpenLinkJoin(context, string, "C002", EnumC2843a.INSTANCE.d(c2730t));
        return Unit.a;
    }

    public static final Unit P(Context context, Uri uri) {
        OpenLinkModuleFacade openLinkModuleFacadeM = t.M();
        String string = uri.toString();
        Intrinsics.i(string, "toString(...)");
        openLinkModuleFacadeM.startConnectionOpenPosting(context, string, "C002");
        return Unit.a;
    }

    public static final Unit R(C3335o c3335o, Context context, Uri uri) {
        c3335o.T(context, uri);
        return Unit.a;
    }

    public final boolean F(Context context, c chatLog, C2730t chatRoom, Uri uri) {
        String string = uri.toString();
        Intrinsics.i(string, "toString(...)");
        if (!s.Y(string, "kakaotalk://calendar/add", false, 2, (Object) null) || O3.q(chatRoom) || O3.g(chatRoom) || O3.C(chatRoom) || !uri.getBooleanQueryParameter("sendertag", false)) {
            return false;
        }
        long userId = chatLog.getUserId();
        if (!chatRoom.V().contains(Long.valueOf(userId))) {
            string = string + "&friendId=" + userId;
        }
        Uri uri2 = Uri.parse(string);
        Intrinsics.i(uri2, "parse(...)");
        return H(context, chatRoom, uri2);
    }

    public final boolean G(Uri uri) {
        Object next;
        String string = uri.toString();
        Intrinsics.i(string, "toString(...)");
        String strSubstring = null;
        if ((!s.Y(string, "https://youtu.be/", false, 2, (Object) null) && !s.Y(string, "https://www.youtube.com/watch", false, 2, (Object) null)) || !a.a.t()) {
            return false;
        }
        Iterator it = CollectionsKt.listOf(new String[]{"https://youtu.be/", "https://www.youtube.com/watch"}).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.Y(string, (String) next, false, 2, (Object) null)) {
                break;
            }
        }
        if (((String) next) != null) {
            if (Intrinsics.e(uri.getPath(), "/watch")) {
                strSubstring = uri.getQueryParameter("v");
            } else {
                String path = uri.getPath();
                if (path != null) {
                    strSubstring = path.substring(1);
                    Intrinsics.i(strSubstring, "substring(...)");
                }
            }
            Tp.a.a.b(new C1938i(82, strSubstring));
        }
        return true;
    }

    public final boolean H(Context context, C2730t chatRoom, Uri uri) {
        return Er.a.m(uri, context, w.n(new Pair[]{TuplesKt.a("BillingReferer", "talk_chatroom_msg"), TuplesKt.a("source_for_kakaomap", "chat"), TuplesKt.a("chatRoomId", String.valueOf(chatRoom.getId()))}), true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean I(Context context, C2730t chatRoom, Uri uri) throws NoWhenBranchMatchedException {
        Intent intentK = Dr.c.k(uri, context, w.n(new Pair[]{TuplesKt.a("BillingReferer", "talk_chatroom_msg"), TuplesKt.a("source_for_kakaomap", "chat"), TuplesKt.a("chatRoomId", String.valueOf(chatRoom.getId()))}));
        if (intentK == null) {
            Intent intentF = IntentUtils.F(context, String.valueOf(Dr.c.i(uri)), O3.C(chatRoom), "cl");
            intentF.addFlags(Op.c.SECRET_CHAT_TYPE);
            intentF.putExtra("referer", "ct");
            intentF.putExtra("chat_id", chatRoom.getId());
            context.startActivity(intentF);
            return true;
        }
        if (!IntentUtils.f.a.e(intentK)) {
            try {
                context.startActivity(intentK);
                return true;
            } catch (ActivityNotFoundException unused) {
                return false;
            }
        }
        try {
            FragmentActivity fragmentActivityD = d.d(context);
            FragmentActivity fragmentActivity = fragmentActivityD instanceof FragmentActivity ? fragmentActivityD : null;
            if (fragmentActivity == null) {
                return false;
            }
            fragmentActivity.startActivityForResult(intentK, 979);
            return true;
        } catch (ActivityNotFoundException unused2) {
            return false;
        }
    }

    public final boolean J(Uri uri) {
        if (!f.R.a(uri.toString())) {
            return false;
        }
        Tp.a.a.b(new C1938i(28, uri.toString()));
        return true;
    }

    public final void K(Context context, c chatLog, C2730t chatRoom, Uri uri, final Function0<Unit> handleAction) {
        if (C2844b.p(chatRoom.y1()) || !h.a.b(chatLog)) {
            handleAction.invoke();
        } else {
            A.a.l(context, chatRoom.getId(), uri.toString(), new Function0() { // from class: yn.n
                public final Object invoke() {
                    return C3335o.L(handleAction);
                }
            });
        }
    }

    public final boolean M(final Context context, c chatLog, final C2730t chatRoom, final Uri uri) {
        Object next;
        if (!S(i.Y, uri)) {
            return false;
        }
        List<String> pathSegments = uri.getPathSegments();
        Intrinsics.i(pathSegments, "getPathSegments(...)");
        Iterator<T> it = pathSegments.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.e((String) next, "vr")) {
                break;
            }
        }
        if (((String) next) != null) {
            EnumC1925a.C002.action(199).h();
        }
        K(context, chatLog, chatRoom, uri, new Function0() { // from class: yn.m
            public final Object invoke() {
                return C3335o.N(context, uri, chatRoom);
            }
        });
        return true;
    }

    public final boolean O(final Context context, c chatLog, C2730t chatRoom, final Uri uri) {
        if (!S(i.Z, uri)) {
            return false;
        }
        K(context, chatLog, chatRoom, uri, new Function0() { // from class: yn.k
            public final Object invoke() {
                return C3335o.P(context, uri);
            }
        });
        return true;
    }

    public final boolean Q(final Context context, c chatLog, C2730t chatRoom, final Uri uri) {
        if (!S(i.a.K(), uri)) {
            return false;
        }
        K(context, chatLog, chatRoom, uri, new Function0() { // from class: yn.l
            public final Object invoke() {
                return C3335o.R(this.C, context, uri);
            }
        });
        return true;
    }

    public final boolean S(Pattern pattern, Uri uri) {
        return pattern.matcher(uri.toString()).matches();
    }

    public final void T(Context context, Uri uri) {
        try {
            Cs.a intent = em.t.a().i().getIntent();
            String string = uri.toString();
            Intrinsics.i(string, "toString(...)");
            context.startActivity(intent.C(context, string));
        } catch (ActivityNotFoundException unused) {
        }
    }

    @Override // ry0.AbstractC3318b
    public boolean g(Context context, c chatLog, C2730t chatRoom, String url, Uri uri, String sid) {
        Intrinsics.j(context, "context");
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(uri, "uri");
        if (url == null || StringsKt__StringsKt.z0(url) || chatLog == null) {
            return false;
        }
        return F(context, chatLog, chatRoom, uri) || H(context, chatRoom, uri);
    }

    @Override // ry0.AbstractC3318b
    public boolean h(Context context, c chatLog, C2730t chatRoom, String url, Uri uri, String sid, boolean auth) {
        Intrinsics.j(context, "context");
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(uri, "uri");
        if (url == null || StringsKt__StringsKt.z0(url) || chatLog == null) {
            return false;
        }
        return M(context, chatLog, chatRoom, uri) || O(context, chatLog, chatRoom, uri) || Q(context, chatLog, chatRoom, uri) || J(uri) || G(uri) || I(context, chatRoom, uri);
    }
}
