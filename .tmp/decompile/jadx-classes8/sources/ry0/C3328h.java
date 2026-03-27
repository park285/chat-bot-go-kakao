package ry0;

import EK.k;
import Er.a;
import QM.b;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.kakao.talk.activity.browser.PlusMessageShareWebViewActivity;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.content.calendar.CalendarContent;
import com.kakao.talk.bubble.leverage.model.content.calendar.CalendarUser;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.db.model.chatlog.h;
import com.kakao.talk.util.IntentUtils;
import eA.C1938i;
import gf.f;
import iq.EnumC2825b;
import iy0.s;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;
import ry0.C0710j;
import ry0.C2730t;
import ry0.C3093Z;
import sP.v;
import yM.t;

/* JADX INFO: renamed from: yn.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UniversalLeverageLinkProcessor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0016J!\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u001fJ)\u0010!\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b!\u0010\"JM\u0010&\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\"\u0010%\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0#j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`$H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010\u001fJ=\u0010)\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0#j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`$2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010*J=\u0010,\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0+H\u0002¢\u0006\u0004\b,\u0010-JC\u0010.\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0+2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u0010\u001f¨\u00061"}, d2 = {"Lyn/h;", "Lyn/b;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lhp/t;", "chatRoom", "", "url", "Landroid/net/Uri;", "uri", "sid", "", "g", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;)Z", "auth", "h", "(Landroid/content/Context;Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Z)Z", "O", "(Ljava/lang/String;)Z", "L", "(Landroid/net/Uri;Lhp/t;)Z", "J", "N", "(Ljava/lang/String;Ljava/lang/String;)Z", "G", "(Landroid/content/Context;Landroid/net/Uri;Lcom/kakao/talk/db/model/chatlog/c;)Z", "I", "(Landroid/content/Context;Landroid/net/Uri;)Z", "K", "D", "(Landroid/content/Context;Ljava/lang/String;Lcom/kakao/talk/db/model/chatlog/c;)Z", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "extraInfoMap", "C", "(Landroid/content/Context;Landroid/net/Uri;Lcom/kakao/talk/db/model/chatlog/c;Ljava/util/HashMap;)Z", "H", "B", "(Lcom/kakao/talk/db/model/chatlog/c;Lhp/t;)Ljava/util/HashMap;", "", "E", "(Landroid/content/Context;Landroid/net/Uri;Lcom/kakao/talk/db/model/chatlog/c;Ljava/util/Map;)Z", "F", "(Landroid/content/Context;Landroid/net/Uri;Lhp/t;Ljava/util/Map;Z)Z", "M", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3328h extends AbstractC3318b {
    public final HashMap<String, String> B(c chatLog, C2730t chatRoom) {
        HashMap<String, String> map = new HashMap<>();
        map.put("BillingReferer", "talk_chatroom_msg");
        map.put("chatRoomId", String.valueOf(chatRoom.getId()));
        if (chatLog != null) {
            String strH1 = chatLog.h1();
            if (strH1 == null) {
                strH1 = "";
            }
            map.put("message", strH1);
            String attachment = chatLog.getAttachment();
            map.put("attachment", attachment != null ? attachment : "");
            map.put("chatLogType", String.valueOf(chatLog.getType()));
            map.put("userId", String.valueOf(chatLog.getUserId()));
            map.put("source_for_kakaomap", "chat");
        }
        return map;
    }

    public final boolean C(Context context, Uri uri, c chatLog, HashMap<String, String> extraInfoMap) {
        return f.a.A(uri, chatLog != null ? chatLog.getSupplement() : null, chatLog != null ? chatLog.getChatRefererType() : null, context, extraInfoMap);
    }

    public final boolean D(Context context, String url, c chatLog) {
        LeverageAttachment leverageAttachmentW2;
        CalendarContent cal;
        List<CalendarUser> listP;
        if (!t.A().getBubbleHelper().a(url)) {
            return false;
        }
        CalendarUser calendarUser = null;
        h hVar = chatLog instanceof h ? (h) chatLog : null;
        if (hVar != null && (leverageAttachmentW2 = hVar.w2()) != null && (cal = leverageAttachmentW2.getCal()) != null && (listP = cal.p()) != null) {
            calendarUser = (CalendarUser) CollectionsKt.getOrNull(listP, 0);
        }
        if (calendarUser == null) {
            return false;
        }
        context.startActivity(t.A().getCalendarIntent().a(context, url, calendarUser));
        return true;
    }

    public final boolean E(Context context, Uri uri, c chatLog, Map<String, String> extraInfoMap) {
        if (a.m(uri, context, extraInfoMap, true)) {
            f.a.G(chatLog != null ? chatLog.getSupplement() : null, chatLog != null ? chatLog.getChatRefererType() : null, uri);
            return true;
        }
        if (Intrinsics.e("chatbot", uri.getHost())) {
            C3093Z.h(context.getString(2132019406), 0, null, 6, null);
            return true;
        }
        try {
            context.startActivity(Dr.c.m(uri));
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean F(Context context, Uri uri, C2730t chatRoom, Map<String, String> extraInfoMap, boolean auth) throws NoWhenBranchMatchedException {
        Intent intentK = Dr.c.k(uri, context, extraInfoMap);
        if (intentK != null) {
            try {
                context.startActivity(intentK);
                return true;
            } catch (ActivityNotFoundException unused) {
                return false;
            }
        }
        Intent intentF = IntentUtils.F(context, String.valueOf(Dr.c.i(uri)), O3.C(chatRoom), "cl");
        intentF.addFlags(Op.c.SECRET_CHAT_TYPE);
        intentF.putExtra("auth", auth);
        context.startActivity(intentF);
        return true;
    }

    public final boolean G(Context context, Uri uri, c chatLog) {
        if (!em.t.a().i().getDrawerModuleUtils().l(uri)) {
            return false;
        }
        if (chatLog == null) {
            return true;
        }
        Uri uriBuild = uri.buildUpon().appendQueryParameter("token", chatLog.h1()).appendQueryParameter("create_date", em.t.a().i().getDrawerModuleUtils().t(chatLog.get_attachmentJson())).build();
        IntentUtils intentUtils = IntentUtils.a;
        Intrinsics.g(uriBuild);
        context.startActivity(intentUtils.A(context, uriBuild));
        return true;
    }

    public final boolean H(Context context, Uri uri) {
        if (!Intrinsics.e(uri.getScheme(), "intent")) {
            return false;
        }
        try {
            Intent uri2 = Intent.parseUri(uri.toString(), 1);
            uri2.addFlags(Op.c.SECRET_CHAT_TYPE);
            context.startActivity(uri2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean I(Context context, Uri uri) {
        if (!t.H().c().h(uri)) {
            return false;
        }
        b bVarC = t.H().c();
        String string = uri.toString();
        Intrinsics.i(string, "toString(...)");
        context.startActivity(bVarC.c(context, string));
        return true;
    }

    public final boolean J(String url) {
        if (!Bh.f.R.a(url)) {
            return false;
        }
        Tp.a.a.b(new C1938i(28, url));
        return true;
    }

    public final boolean K(Context context, Uri uri) {
        if (!aK.a.a.f(uri)) {
            return false;
        }
        Tp.a.a.b(new C1938i(EnumC2825b.GCM_TAG_BITS_LENGTH, uri));
        return true;
    }

    public final boolean L(Uri uri, C2730t chatRoom) {
        k.a aVar = k.a;
        if (aVar.b(uri)) {
            return aVar.a(uri, chatRoom.y1());
        }
        return false;
    }

    public final boolean M(Context context, Uri uri) {
        String path;
        if (!Intrinsics.e(uri.getHost(), C0710j.P) || (path = uri.getPath()) == null || !s.Y(path, "/message/", false, 2, (Object) null)) {
            return false;
        }
        PlusMessageShareWebViewActivity.a aVar = PlusMessageShareWebViewActivity.R;
        String string = uri.toString();
        Intrinsics.i(string, "toString(...)");
        context.startActivity(aVar.a(context, string));
        return true;
    }

    public final boolean N(String url, String sid) {
        if (!Intrinsics.e(sid, "sharp") || !v.a.I(url)) {
            return false;
        }
        Tp.a.a.b(new C1938i(29, new Object[]{url, -1L}));
        return true;
    }

    public final boolean O(String url) {
        return s.W(url, "file://", true);
    }

    @Override // ry0.AbstractC3318b
    public boolean g(Context context, c chatLog, C2730t chatRoom, String url, Uri uri, String sid) {
        Intrinsics.j(context, "context");
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(uri, "uri");
        if (url == null || StringsKt__StringsKt.z0(url) || O(url)) {
            return false;
        }
        HashMap<String, String> mapB = B(chatLog, chatRoom);
        return Intrinsics.e("kakaobot", uri.getScheme()) ? C(context, uri, chatLog, mapB) : (L(uri, chatRoom) || G(context, uri, chatLog) || I(context, uri) || K(context, uri) || H(context, uri)) || E(context, uri, chatLog, mapB);
    }

    @Override // ry0.AbstractC3318b
    public boolean h(Context context, c chatLog, C2730t chatRoom, String url, Uri uri, String sid, boolean auth) {
        Intrinsics.j(context, "context");
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(uri, "uri");
        if (url == null || StringsKt__StringsKt.z0(url)) {
            return false;
        }
        return J(url) || N(url, sid) || D(context, url, chatLog) || I(context, uri) || M(context, uri) || F(context, uri, chatRoom, B(chatLog, chatRoom), auth);
    }
}
