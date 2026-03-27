package Gs;

import Au.s;
import Kw0.v;
import Xd.n;
import android.content.Context;
import android.net.Uri;
import com.kakao.talk.drawer.model.UserInfoResponse;
import com.kakao.talk.drawer.warehouse.model.CheckTokenRequestParams;
import com.kakao.talk.drawer.warehouse.model.SelfDeleteAllParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;
import ry0.C2730t;

/* JADX INFO: compiled from: IDrawerModuleUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0014H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020\u00162\b\u0010(\u001a\u0004\u0018\u00010'H&¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u001eH&¢\u0006\u0004\b,\u0010-J!\u00101\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.2\b\u00100\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u000bH&¢\u0006\u0004\b4\u00105J!\u00108\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00162\b\b\u0002\u00107\u001a\u00020\u0007H&¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u00162\b\b\u0002\u00107\u001a\u00020\u0007H&¢\u0006\u0004\b:\u00109J\u0017\u0010;\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u0016H&¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u0016H&¢\u0006\u0004\b=\u0010<J\u0017\u0010>\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u0016H&¢\u0006\u0004\b>\u0010<J\u000f\u0010?\u001a\u00020\u0016H&¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0004H&¢\u0006\u0004\bA\u0010BJ\u0018\u0010C\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0004\bC\u0010DJ%\u0010K\u001a\u00020J2\u0006\u0010F\u001a\u00020E2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020H0GH&¢\u0006\u0004\bK\u0010LJ\u0016\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015H¦@¢\u0006\u0004\bM\u0010\u001dJ3\u0010R\u001a\u00020\u00042\u0006\u0010O\u001a\u00020N2\b\b\u0002\u0010P\u001a\u00020\u00072\u0010\b\u0002\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010GH&¢\u0006\u0004\bR\u0010S¨\u0006T"}, d2 = {"LGs/b;", "", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)V", "", "k", "()Z", "isRunningChatBackupRestore", "", "chatId", "Lcom/kakao/talk/drawer/warehouse/model/SelfDeleteAllParams;", "params", "LKw0/b;", "q", "(JLcom/kakao/talk/drawer/warehouse/model/SelfDeleteAllParams;)LKw0/b;", "Lcom/kakao/talk/drawer/warehouse/model/CheckTokenRequestParams;", "requestBody", "LKw0/v;", "", "", "w", "(Lcom/kakao/talk/drawer/warehouse/model/CheckTokenRequestParams;)LKw0/v;", "Lcom/kakao/talk/drawer/model/UserInfoResponse;", "getUserInfo", "()LKw0/v;", "s", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LAu/s;", "mediaItem", "LOp/c;", "i", "(LAu/s;)LOp/c;", "Landroid/net/Uri;", "uri", "l", "(Landroid/net/Uri;)Z", "Lorg/json/JSONObject;", "attachmentJson", "t", "(Lorg/json/JSONObject;)Ljava/lang/String;", "item", "o", "(LAu/s;)V", "Lcom/kakao/talk/drawer/model/a;", "attributes", "fileLength", "v", "(Lcom/kakao/talk/drawer/model/a;Ljava/lang/Long;)V", "millis", "n", "(J)Ljava/lang/String;", "token", "isThumbnail", "h", "(Ljava/lang/String;Z)Ljava/lang/String;", "c", "e", "(Ljava/lang/String;)Ljava/lang/String;", "b", "u", "m", "()Ljava/lang/String;", "j", "()V", "p", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LXd/n;", "fragment", "Lkotlin/Function0;", "Lhp/t;", "getChatRoom", "Lxu/a;", "f", "(LXd/n;Lkotlin/jvm/functions/Function0;)Lxu/a;", "r", "", "throwable", "ignoreError", "afterConfirm", "a", "(Ljava/lang/Throwable;ZLkotlin/jvm/functions/Function0;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: IDrawerModuleUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(b bVar, Throwable th, boolean z, Function0 function0, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleException");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                function0 = null;
            }
            bVar.a(th, z, function0);
        }

        public static /* synthetic */ String b(b bVar, String str, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: imageTokenToContentUrl");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return bVar.h(str, z);
        }

        public static /* synthetic */ String c(b bVar, String str, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: videoTokenToContentUrl");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return bVar.c(str, z);
        }
    }

    void a(Throwable throwable, boolean ignoreError, Function0<Unit> afterConfirm);

    String b(String token);

    String c(String token, boolean isThumbnail);

    String e(String token);

    xu.a f(n fragment, Function0<C2730t> getChatRoom);

    void g(Context context);

    v<UserInfoResponse> getUserInfo();

    String h(String token, boolean isThumbnail);

    Op.c i(s mediaItem);

    boolean isRunningChatBackupRestore();

    void j();

    boolean k();

    boolean l(Uri uri);

    String m();

    String n(long millis);

    void o(s item);

    Object p(long j, Continuation<? super Boolean> continuation);

    Kw0.b q(long chatId, SelfDeleteAllParams params);

    Object r(Continuation<? super List<Long>> continuation);

    Object s(Continuation<? super UserInfoResponse> continuation);

    String t(JSONObject attachmentJson);

    String u(String token);

    void v(com.kakao.talk.drawer.model.a attributes, Long fileLength);

    v<List<String>> w(CheckTokenRequestParams requestBody);
}
