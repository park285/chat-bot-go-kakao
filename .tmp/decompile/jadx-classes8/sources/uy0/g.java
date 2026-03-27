package uy0;

import Au.s;
import Gs.b;
import Kw0.v;
import Op.c;
import Xd.n;
import android.content.Context;
import android.net.Uri;
import com.kakao.talk.drawer.error.DrawerModuleLoadFailedNoticeActivity;
import com.kakao.talk.drawer.model.UserInfoResponse;
import com.kakao.talk.drawer.warehouse.model.CheckTokenRequestParams;
import com.kakao.talk.drawer.warehouse.model.SelfDeleteAllParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ry0.C2730t;
import xu.a;

/* JADX INFO: compiled from: DummyDrawerModuleUtil.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ#\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001bH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020 H\u0016¢\u0006\u0004\b.\u0010/J!\u00103\u001a\u00020\u00062\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u0014H\u0016¢\u0006\u0004\b6\u00107J\u001f\u0010:\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\b<\u0010;J\u0017\u0010=\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H\u0016¢\u0006\u0004\b?\u0010>J\u0017\u0010@\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H\u0016¢\u0006\u0004\b@\u0010>J%\u0010G\u001a\u00020F2\u0006\u0010B\u001a\u00020A2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020D0CH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0011H\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010\u0003J\u0018\u0010L\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\bL\u0010MJ\u0016\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H\u0096@¢\u0006\u0004\bN\u0010\u001fJ/\u0010S\u001a\u00020\u00062\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020\t2\u000e\u0010R\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010CH\u0016¢\u0006\u0004\bS\u0010TR\u001a\u0010W\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b?\u0010U\u001a\u0004\bV\u0010J¨\u0006X"}, d2 = {"LAs/g;", "LGs/b;", "<init>", "()V", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)V", "", "k", "()Z", "isRunningChatBackupRestore", "Lcom/kakao/talk/drawer/warehouse/model/CheckTokenRequestParams;", "requestBody", "LKw0/v;", "", "", "w", "(Lcom/kakao/talk/drawer/warehouse/model/CheckTokenRequestParams;)LKw0/v;", "", "chatId", "Lcom/kakao/talk/drawer/warehouse/model/SelfDeleteAllParams;", "params", "LKw0/b;", "q", "(JLcom/kakao/talk/drawer/warehouse/model/SelfDeleteAllParams;)LKw0/b;", "Lcom/kakao/talk/drawer/model/UserInfoResponse;", "getUserInfo", "()LKw0/v;", "s", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LAu/s;", "mediaItem", "LOp/c;", "i", "(LAu/s;)LOp/c;", "Landroid/net/Uri;", "uri", "l", "(Landroid/net/Uri;)Z", "Lorg/json/JSONObject;", "attachmentJson", "t", "(Lorg/json/JSONObject;)Ljava/lang/String;", "item", "o", "(LAu/s;)V", "Lcom/kakao/talk/drawer/model/a;", "attributes", "fileLength", "v", "(Lcom/kakao/talk/drawer/model/a;Ljava/lang/Long;)V", "millis", "n", "(J)Ljava/lang/String;", "token", "isThumbnail", "h", "(Ljava/lang/String;Z)Ljava/lang/String;", "c", "e", "(Ljava/lang/String;)Ljava/lang/String;", "b", "u", "LXd/n;", "fragment", "Lkotlin/Function0;", "Lhp/t;", "getChatRoom", "Lxu/a;", "f", "(LXd/n;Lkotlin/jvm/functions/Function0;)Lxu/a;", "m", "()Ljava/lang/String;", "j", "p", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "", "throwable", "ignoreError", "afterConfirm", "a", "(Ljava/lang/Throwable;ZLkotlin/jvm/functions/Function0;)V", "Ljava/lang/String;", "getDrawerConfigCanonicalName", "drawerConfigCanonicalName", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g implements b {
    public static final g a = new g();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final String drawerConfigCanonicalName = "";

    @Override // Gs.b
    public void a(Throwable throwable, boolean ignoreError, Function0<Unit> afterConfirm) {
        Intrinsics.j(throwable, "throwable");
    }

    @Override // Gs.b
    public String b(String token) {
        Intrinsics.j(token, "token");
        return "";
    }

    @Override // Gs.b
    public String c(String token, boolean isThumbnail) {
        Intrinsics.j(token, "token");
        return "";
    }

    @Override // Gs.b
    public String e(String token) {
        Intrinsics.j(token, "token");
        return "";
    }

    @Override // Gs.b
    public a f(n fragment, Function0<C2730t> getChatRoom) {
        Intrinsics.j(fragment, "fragment");
        Intrinsics.j(getChatRoom, "getChatRoom");
        DrawerModuleLoadFailedNoticeActivity.Companion companion = DrawerModuleLoadFailedNoticeActivity.INSTANCE;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        fragment.startActivity(companion.a(contextRequireContext));
        return new a(fragment);
    }

    @Override // Gs.b
    public void g(Context context) {
        Intrinsics.j(context, "context");
    }

    @Override // Gs.b
    public v<UserInfoResponse> getUserInfo() {
        v<UserInfoResponse> vVarR = v.r(new UnsupportedOperationException("DummyDrawerModuleUtil does not support getUserInfo() method."));
        Intrinsics.i(vVarR, "error(...)");
        return vVarR;
    }

    @Override // Gs.b
    public String h(String token, boolean isThumbnail) {
        Intrinsics.j(token, "token");
        return "";
    }

    @Override // Gs.b
    public c i(s mediaItem) {
        Intrinsics.j(mediaItem, "mediaItem");
        throw new UnsupportedOperationException("DummyDrawerModuleUtil does not support getChatMessageType() method.");
    }

    @Override // Gs.b
    public boolean isRunningChatBackupRestore() {
        return false;
    }

    @Override // Gs.b
    public boolean k() {
        return false;
    }

    @Override // Gs.b
    public boolean l(Uri uri) {
        Intrinsics.j(uri, "uri");
        return false;
    }

    @Override // Gs.b
    public String m() {
        return "";
    }

    @Override // Gs.b
    public String n(long millis) {
        return "";
    }

    @Override // Gs.b
    public void o(s item) {
        Intrinsics.j(item, "item");
    }

    @Override // Gs.b
    public Object p(long j, Continuation<? super Boolean> continuation) {
        return Boxing.a(false);
    }

    @Override // Gs.b
    public Kw0.b q(long chatId, SelfDeleteAllParams params) {
        Intrinsics.j(params, "params");
        Kw0.b bVarI = Kw0.b.i(new UnsupportedOperationException("DummyDrawerModuleUtil does not support selfDeleteAllMessage() method."));
        Intrinsics.i(bVarI, "error(...)");
        return bVarI;
    }

    @Override // Gs.b
    public Object r(Continuation<? super List<Long>> continuation) {
        return CollectionsKt.emptyList();
    }

    @Override // Gs.b
    public Object s(Continuation<? super UserInfoResponse> continuation) {
        throw new UnsupportedOperationException("DummyDrawerModuleUtil does not support getUserInfoSuspend() method.");
    }

    @Override // Gs.b
    public String t(JSONObject attachmentJson) {
        throw new UnsupportedOperationException("DummyDrawerModuleUtil does not support parseAuthCodeTimestamp() method.");
    }

    @Override // Gs.b
    public String u(String token) {
        Intrinsics.j(token, "token");
        return "";
    }

    @Override // Gs.b
    public void v(com.kakao.talk.drawer.model.a attributes, Long fileLength) {
        Intrinsics.j(attributes, "attributes");
    }

    @Override // Gs.b
    public v<List<String>> w(CheckTokenRequestParams requestBody) {
        Intrinsics.j(requestBody, "requestBody");
        throw new UnsupportedOperationException("DummyDrawerModuleUtil does not support checkDrawerTokens() method.");
    }

    @Override // Gs.b
    public void j() {
    }
}
