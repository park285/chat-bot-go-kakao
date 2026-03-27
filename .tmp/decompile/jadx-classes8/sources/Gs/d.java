package Gs;

import ZB0.s;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.kakao.talk.activity.chatroom.setting.WarehouseChatRoomInformationActivity;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.drawer.warehouse.repository.api.data.ContentIdentifier;
import com.kakao.talk.drawer.warehouse.repository.api.request.InviteMembersRequest;
import com.kakao.talk.drawer.warehouse.repository.api.request.LeaveChatRequest;
import com.kakao.talk.drawer.warehouse.repository.api.request.PrivateKeyInfo;
import com.kakao.talk.drawer.warehouse.repository.api.response.ChatItem;
import com.kakao.talk.drawer.warehouse.repository.api.response.InviteResponse;
import com.kakao.talk.drawer.warehouse.repository.api.response.RegisterPrivateKeyResponse;
import com.kakao.talk.widget.ViewBindable;
import ii.c;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import ls.C2928a;
import ry0.C2730t;
import zf.i0;

/* JADX INFO: compiled from: IWarehouseModuleUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J!\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u00152\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001b2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b#\u0010$J%\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0\u001b2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0011H&¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0\u001b2\b\b\u0001\u0010\u0018\u001a\u00020\u0011H&¢\u0006\u0004\b(\u0010)J%\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u001b2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\bH&¢\u0006\u0004\b,\u0010-J'\u00104\u001a\n\u0012\u0006\b\u0001\u0012\u000203022\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H&¢\u0006\u0004\b4\u00105J-\u0010:\u001a\u00020\"2\u0006\u00107\u001a\u0002062\u0006\u0010\u0018\u001a\u00020\u00112\f\u00109\u001a\b\u0012\u0004\u0012\u00020\"08H&¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\"H&¢\u0006\u0004\b<\u0010=JH\u0010G\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010?\u001a\u00020>2'\u0010F\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020B0A¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(E\u0012\u0004\u0012\u00020\"0@H&¢\u0006\u0004\bG\u0010HJ-\u0010N\u001a\u00020\"2\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020K2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020\"08H&¢\u0006\u0004\bN\u0010OJG\u0010V\u001a\u00020\"2\u0006\u0010J\u001a\u00020P2\u0006\u0010L\u001a\u00020K2\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\u00042\u0006\u0010U\u001a\u00020\u00042\u0006\u00107\u001a\u000206H&¢\u0006\u0004\bV\u0010WJ:\u0010Y\u001a\u00020\"2\u0006\u0010J\u001a\u00020P2!\u0010F\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(X\u0012\u0004\u0012\u00020\"0@H&¢\u0006\u0004\bY\u0010ZJ3\u0010^\u001a\u00020\"2\u0006\u0010\\\u001a\u00020[2\b\b\u0002\u0010T\u001a\u00020\u00042\u0010\b\u0002\u0010]\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u000108H&¢\u0006\u0004\b^\u0010_J!\u0010c\u001a\u00020\u00042\b\u0010a\u001a\u0004\u0018\u00010`2\u0006\u0010b\u001a\u00020\u0011H&¢\u0006\u0004\bc\u0010dJ-\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040h2\u0006\u0010f\u001a\u00020e2\b\b\u0002\u0010g\u001a\u000200H&¢\u0006\u0004\bi\u0010jJ.\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040h2\u0006\u0010f\u001a\u00020e2\b\b\u0002\u0010g\u001a\u000200H¦@¢\u0006\u0004\bk\u0010lJ!\u0010m\u001a\u00020\u00042\u0006\u0010f\u001a\u00020e2\b\b\u0002\u0010g\u001a\u000200H&¢\u0006\u0004\bm\u0010nJ%\u0010p\u001a\u00020\u00042\u0006\u0010f\u001a\u00020e2\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\b0AH&¢\u0006\u0004\bp\u0010qJ1\u0010t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020r0A0\u001b2\u0006\u0010\u0018\u001a\u00020\u00112\f\u0010s\u001a\b\u0012\u0004\u0012\u00020r0AH&¢\u0006\u0004\bt\u0010uJ\u0017\u0010x\u001a\u00020\"2\u0006\u0010w\u001a\u00020vH&¢\u0006\u0004\bx\u0010yJ\u0017\u0010z\u001a\u00020\"2\u0006\u0010L\u001a\u00020KH&¢\u0006\u0004\bz\u0010{J)\u0010\u007f\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010}\u001a\u00020|2\u0006\u0010~\u001a\u00020|H¦@¢\u0006\u0005\b\u007f\u0010\u0080\u0001J.\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00012\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010X\u001a\u00020\b2\u0007\u0010\u0081\u0001\u001a\u00020\bH&¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J#\u0010\u0085\u0001\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00112\u0007\u0010\u0081\u0001\u001a\u00020\bH&¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u0087\u0001"}, d2 = {"LGs/d;", "", "Landroid/content/Intent;", "data", "", "n", "(Landroid/content/Intent;)Z", "v", "", "token", "isThumbnail", "c", "(Ljava/lang/String;Z)Ljava/lang/String;", "C", "(Ljava/lang/String;)Ljava/lang/String;", "e", "b", "", "chatroomId", "Ljava/util/Comparator;", "Lcom/kakao/talk/db/model/Friend;", "Lkotlin/Comparator;", "l", "(J)Ljava/util/Comparator;", "chatId", "Lcom/kakao/talk/drawer/warehouse/repository/api/request/InviteMembersRequest;", "requestBody", "Lretrofit2/d;", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/InviteResponse;", "A", "(JLcom/kakao/talk/drawer/warehouse/repository/api/request/InviteMembersRequest;)Lretrofit2/d;", "userId", "Lcom/kakao/talk/drawer/warehouse/repository/api/request/LeaveChatRequest;", "blocked", "", "E", "(JLjava/lang/String;Lcom/kakao/talk/drawer/warehouse/repository/api/request/LeaveChatRequest;)Lretrofit2/d;", "logId", "d", "(JJ)Lretrofit2/d;", "f", "(J)Lretrofit2/d;", "profileImageUrl", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItem;", "D", "(JLjava/lang/String;)Lretrofit2/d;", "Landroid/view/ViewGroup;", "parent", "", "bindingType", "Lii/c$a;", "Lcom/kakao/talk/widget/ViewBindable;", "k", "(Landroid/view/ViewGroup;I)Lii/c$a;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "targetAction", "q", "(Landroid/content/Context;JLkotlin/jvm/functions/Function0;)V", "p", "()V", "", "userIds", "Lkotlin/Function1;", "", "Lcom/kakao/talk/drawer/warehouse/repository/api/request/PrivateKeyInfo;", "Lkotlin/ParameterName;", "name", "privateKeyInfos", "onFinished", "u", "(J[JLkotlin/jvm/functions/Function1;)V", "Lcom/kakao/talk/activity/chatroom/setting/WarehouseChatRoomInformationActivity;", "activityResult", "Lhp/t;", "chatRoom", "reloadSetting", "r", "(Lcom/kakao/talk/activity/chatroom/setting/WarehouseChatRoomInformationActivity;Lhp/t;Lkotlin/jvm/functions/Function0;)V", "Lcom/kakao/talk/activity/d;", "Lzf/i0;", "chatLogItem", "scrollUpper", "ignoreError", "isAuto", "j", "(Lcom/kakao/talk/activity/d;Lhp/t;Lzf/i0;ZZZLandroid/content/Context;)V", "privateKey", "s", "(Lcom/kakao/talk/activity/d;Lkotlin/jvm/functions/Function1;)V", "", "throwable", "afterConfirm", "a", "(Ljava/lang/Throwable;ZLkotlin/jvm/functions/Function0;)V", "Lls/a;", "changeMetaPushDto", "targetChatId", "m", "(Lls/a;J)Z", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "position", "Lkotlin/Pair;", "w", "(Lcom/kakao/talk/db/model/chatlog/c;I)Lkotlin/Pair;", "y", "(Lcom/kakao/talk/db/model/chatlog/c;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "(Lcom/kakao/talk/db/model/chatlog/c;I)Z", "tokens", "o", "(Lcom/kakao/talk/db/model/chatlog/c;Ljava/util/List;)Z", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "contentIdentifiers", "i", "(JLjava/util/List;)Lretrofit2/d;", "Landroid/view/ViewStub;", "viewStub", "g", "(Landroid/view/ViewStub;)V", "t", "(Lhp/t;)V", "", "latitude", "longitude", "x", "(JDDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pinCode", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/RegisterPrivateKeyResponse;", "h", "(JLjava/lang/String;Ljava/lang/String;)Lcom/kakao/talk/drawer/warehouse/repository/api/response/RegisterPrivateKeyResponse;", "z", "(JLjava/lang/String;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d {

    /* JADX INFO: compiled from: IWarehouseModuleUtils.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(d dVar, Throwable th, boolean z, Function0 function0, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleException");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                function0 = null;
            }
            dVar.a(th, z, function0);
        }

        public static /* synthetic */ boolean b(d dVar, com.kakao.talk.db.model.chatlog.c cVar, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isExistingContentByBlocking");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return dVar.B(cVar, i);
        }

        public static /* synthetic */ Object c(d dVar, com.kakao.talk.db.model.chatlog.c cVar, int i, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: useKageType");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return dVar.y(cVar, i, continuation);
        }

        public static /* synthetic */ Pair d(d dVar, com.kakao.talk.db.model.chatlog.c cVar, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: useKageTypeByBlocking");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return dVar.w(cVar, i);
        }

        public static /* synthetic */ String e(d dVar, String str, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: videoTokenToContentUrl");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return dVar.c(str, z);
        }
    }

    retrofit2.d<InviteResponse> A(long chatId, InviteMembersRequest requestBody);

    boolean B(com.kakao.talk.db.model.chatlog.c chatLog, int position);

    String C(String token);

    retrofit2.d<ChatItem> D(long chatId, String profileImageUrl);

    retrofit2.d<Unit> E(long chatId, String userId, LeaveChatRequest blocked);

    void a(Throwable throwable, boolean ignoreError, Function0<Unit> afterConfirm);

    String b(String token);

    String c(String token, boolean isThumbnail);

    retrofit2.d<Unit> d(long chatId, long logId);

    String e(String token);

    retrofit2.d<Unit> f(@s("chatId") long chatId);

    void g(ViewStub viewStub);

    RegisterPrivateKeyResponse h(long chatId, String privateKey, String pinCode);

    retrofit2.d<List<ContentIdentifier>> i(long chatId, List<ContentIdentifier> contentIdentifiers);

    void j(com.kakao.talk.activity.d activityResult, C2730t chatRoom, i0 chatLogItem, boolean scrollUpper, boolean ignoreError, boolean isAuto, Context context);

    c.a<? extends ViewBindable> k(ViewGroup parent, int bindingType);

    Comparator<Friend> l(long chatroomId);

    boolean m(C2928a changeMetaPushDto, long targetChatId);

    boolean n(Intent data);

    boolean o(com.kakao.talk.db.model.chatlog.c chatLog, List<String> tokens);

    void p();

    void q(Context context, long chatId, Function0<Unit> targetAction);

    void r(WarehouseChatRoomInformationActivity activityResult, C2730t chatRoom, Function0<Unit> reloadSetting);

    void s(com.kakao.talk.activity.d activityResult, Function1<? super String, Unit> onFinished);

    void t(C2730t chatRoom);

    void u(long chatroomId, long[] userIds, Function1<? super List<PrivateKeyInfo>, Unit> onFinished);

    boolean v(Intent data);

    Pair<Boolean, Boolean> w(com.kakao.talk.db.model.chatlog.c chatLog, int position);

    Object x(long j, double d, double d2, Continuation<? super String> continuation);

    Object y(com.kakao.talk.db.model.chatlog.c cVar, int i, Continuation<? super Pair<Boolean, Boolean>> continuation);

    boolean z(long chatId, String pinCode);
}
