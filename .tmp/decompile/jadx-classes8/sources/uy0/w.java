package uy0;

import Gs.d;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.kakao.talk.activity.chatroom.setting.WarehouseChatRoomInformationActivity;
import com.kakao.talk.activity.friend.b;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.drawer.warehouse.repository.api.data.ContentIdentifier;
import com.kakao.talk.drawer.warehouse.repository.api.request.InviteMembersRequest;
import com.kakao.talk.drawer.warehouse.repository.api.request.LeaveChatRequest;
import com.kakao.talk.drawer.warehouse.repository.api.request.PrivateKeyInfo;
import com.kakao.talk.drawer.warehouse.repository.api.response.ChatItem;
import com.kakao.talk.drawer.warehouse.repository.api.response.InviteResponse;
import com.kakao.talk.drawer.warehouse.repository.api.response.RegisterPrivateKeyResponse;
import com.kakao.talk.widget.ViewBindable;
import ii.c;
import ii.v;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ls.C2928a;
import ry0.C2730t;
import zf.i0;

/* JADX INFO: compiled from: DummyWarehouseUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J/\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00062\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010!J'\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020'0&2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170+2\u0006\u0010*\u001a\u00020\u001bH\u0016¢\u0006\u0004\b,\u0010-J%\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00170+2\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u001bH\u0016¢\u0006\u0004\b/\u00100J%\u00104\u001a\b\u0012\u0004\u0012\u0002030+2\u0006\u0010*\u001a\u00020\u001b2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b4\u00105J-\u00109\u001a\b\u0012\u0004\u0012\u00020\u00170+2\u0006\u0010*\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\n2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J-\u0010>\u001a\u00020\u00172\u0006\u0010<\u001a\u00020;2\u0006\u0010*\u001a\u00020\u001b2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0017H\u0016¢\u0006\u0004\b@\u0010\u0003JH\u0010J\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020A2'\u0010I\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020E0D¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(H\u0012\u0004\u0012\u00020\u00170CH\u0016¢\u0006\u0004\bJ\u0010KJ-\u0010Q\u001a\u00020\u00172\u0006\u0010M\u001a\u00020L2\u0006\u0010O\u001a\u00020N2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\bQ\u0010RJG\u0010X\u001a\u00020\u00172\u0006\u0010M\u001a\u00020S2\u0006\u0010O\u001a\u00020N2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\u00062\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\bX\u0010YJ:\u0010[\u001a\u00020\u00172\u0006\u0010M\u001a\u00020S2!\u0010I\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(Z\u0012\u0004\u0012\u00020\u00170CH\u0016¢\u0006\u0004\b[\u0010\\J%\u0010_\u001a\b\u0012\u0004\u0012\u00020^0+2\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010]\u001a\u00020\nH\u0016¢\u0006\u0004\b_\u0010`J!\u0010d\u001a\u00020\u00062\b\u0010b\u001a\u0004\u0018\u00010a2\u0006\u0010c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bd\u0010eJ+\u0010j\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060i2\u0006\u0010g\u001a\u00020f2\u0006\u0010h\u001a\u00020$H\u0016¢\u0006\u0004\bj\u0010kJ,\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060i2\u0006\u0010g\u001a\u00020f2\u0006\u0010h\u001a\u00020$H\u0096@¢\u0006\u0004\bl\u0010mJ\u001f\u0010n\u001a\u00020\u00062\u0006\u0010g\u001a\u00020f2\u0006\u0010h\u001a\u00020$H\u0016¢\u0006\u0004\bn\u0010oJ%\u0010q\u001a\u00020\u00062\u0006\u0010g\u001a\u00020f2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\n0DH\u0016¢\u0006\u0004\bq\u0010rJ1\u0010u\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020s0D0+2\u0006\u0010*\u001a\u00020\u001b2\f\u0010t\u001a\b\u0012\u0004\u0012\u00020s0DH\u0016¢\u0006\u0004\bu\u0010vJ\u0017\u0010y\u001a\u00020\u00172\u0006\u0010x\u001a\u00020wH\u0016¢\u0006\u0004\by\u0010zJ\u0017\u0010{\u001a\u00020\u00172\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\b{\u0010|J+\u0010\u0080\u0001\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010~\u001a\u00020}2\u0006\u0010\u007f\u001a\u00020}H\u0096@¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J.\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00012\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010Z\u001a\u00020\n2\u0007\u0010\u0082\u0001\u001a\u00020\nH\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J#\u0010\u0086\u0001\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u001b2\u0007\u0010\u0082\u0001\u001a\u00020\nH\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001e\u0010\u008b\u0001\u001a\u00020\n8\u0016X\u0096D¢\u0006\u000f\n\u0005\b\u0012\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008c\u0001"}, d2 = {"LAs/w;", "LGs/d;", "<init>", "()V", "Landroid/content/Intent;", "data", "", "n", "(Landroid/content/Intent;)Z", "v", "", "token", "isThumbnail", "c", "(Ljava/lang/String;Z)Ljava/lang/String;", "C", "(Ljava/lang/String;)Ljava/lang/String;", "e", "b", "", "throwable", "ignoreError", "Lkotlin/Function0;", "", "afterConfirm", "a", "(Ljava/lang/Throwable;ZLkotlin/jvm/functions/Function0;)V", "", "chatroomId", "Ljava/util/Comparator;", "Lcom/kakao/talk/db/model/Friend;", "Lkotlin/Comparator;", "l", "(J)Ljava/util/Comparator;", "Landroid/view/ViewGroup;", "parent", "", "bindingType", "Lii/c$a;", "Lcom/kakao/talk/widget/ViewBindable;", "k", "(Landroid/view/ViewGroup;I)Lii/c$a;", "chatId", "Lretrofit2/d;", "f", "(J)Lretrofit2/d;", "logId", "d", "(JJ)Lretrofit2/d;", "Lcom/kakao/talk/drawer/warehouse/repository/api/request/InviteMembersRequest;", "requestBody", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/InviteResponse;", "A", "(JLcom/kakao/talk/drawer/warehouse/repository/api/request/InviteMembersRequest;)Lretrofit2/d;", "userId", "Lcom/kakao/talk/drawer/warehouse/repository/api/request/LeaveChatRequest;", "blocked", "E", "(JLjava/lang/String;Lcom/kakao/talk/drawer/warehouse/repository/api/request/LeaveChatRequest;)Lretrofit2/d;", "Landroid/content/Context;", "context", "targetAction", "q", "(Landroid/content/Context;JLkotlin/jvm/functions/Function0;)V", "p", "", "userIds", "Lkotlin/Function1;", "", "Lcom/kakao/talk/drawer/warehouse/repository/api/request/PrivateKeyInfo;", "Lkotlin/ParameterName;", "name", "privateKeyInfos", "onFinished", "u", "(J[JLkotlin/jvm/functions/Function1;)V", "Lcom/kakao/talk/activity/chatroom/setting/WarehouseChatRoomInformationActivity;", "activityResult", "Lhp/t;", "chatRoom", "reloadSetting", "r", "(Lcom/kakao/talk/activity/chatroom/setting/WarehouseChatRoomInformationActivity;Lhp/t;Lkotlin/jvm/functions/Function0;)V", "Lcom/kakao/talk/activity/d;", "Lzf/i0;", "chatLogItem", "scrollUpper", "isAuto", "j", "(Lcom/kakao/talk/activity/d;Lhp/t;Lzf/i0;ZZZLandroid/content/Context;)V", "privateKey", "s", "(Lcom/kakao/talk/activity/d;Lkotlin/jvm/functions/Function1;)V", "profileImageUrl", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/ChatItem;", "D", "(JLjava/lang/String;)Lretrofit2/d;", "Lls/a;", "changeMetaPushDto", "targetChatId", "m", "(Lls/a;J)Z", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "position", "Lkotlin/Pair;", "w", "(Lcom/kakao/talk/db/model/chatlog/c;I)Lkotlin/Pair;", "y", "(Lcom/kakao/talk/db/model/chatlog/c;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "(Lcom/kakao/talk/db/model/chatlog/c;I)Z", "tokens", "o", "(Lcom/kakao/talk/db/model/chatlog/c;Ljava/util/List;)Z", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "contentIdentifiers", "i", "(JLjava/util/List;)Lretrofit2/d;", "Landroid/view/ViewStub;", "viewStub", "g", "(Landroid/view/ViewStub;)V", "t", "(Lhp/t;)V", "", "latitude", "longitude", "x", "(JDDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pinCode", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/RegisterPrivateKeyResponse;", "h", "(JLjava/lang/String;Ljava/lang/String;)Lcom/kakao/talk/drawer/warehouse/repository/api/response/RegisterPrivateKeyResponse;", "z", "(JLjava/lang/String;)Z", "Ljava/lang/String;", "getWarehouseConfigCanonicalName", "()Ljava/lang/String;", "warehouseConfigCanonicalName", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w implements d {
    public static final w a = new w();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final String warehouseConfigCanonicalName = "";

    public static final int G(Friend friend, Friend friend2) {
        return 0;
    }

    @Override // Gs.d
    public retrofit2.d<InviteResponse> A(long chatId, InviteMembersRequest requestBody) {
        Intrinsics.j(requestBody, "requestBody");
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support inviteWarehouse() method.");
    }

    @Override // Gs.d
    public boolean B(c chatLog, int position) {
        Intrinsics.j(chatLog, "chatLog");
        return false;
    }

    @Override // Gs.d
    public String C(String token) {
        Intrinsics.j(token, "token");
        return "";
    }

    @Override // Gs.d
    public retrofit2.d<ChatItem> D(long chatId, String profileImageUrl) {
        Intrinsics.j(profileImageUrl, "profileImageUrl");
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support updateChatProfile() method.");
    }

    @Override // Gs.d
    public retrofit2.d<Unit> E(long chatId, String userId, LeaveChatRequest blocked) {
        Intrinsics.j(userId, "userId");
        Intrinsics.j(blocked, "blocked");
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support leaveWarehouse() method.");
    }

    @Override // Gs.d
    public void a(Throwable throwable, boolean ignoreError, Function0<Unit> afterConfirm) {
        Intrinsics.j(throwable, "throwable");
    }

    @Override // Gs.d
    public String b(String token) {
        Intrinsics.j(token, "token");
        return "";
    }

    @Override // Gs.d
    public String c(String token, boolean isThumbnail) {
        Intrinsics.j(token, "token");
        return "";
    }

    @Override // Gs.d
    public retrofit2.d<Unit> d(long chatId, long logId) {
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support hideChatLogs() method.");
    }

    @Override // Gs.d
    public String e(String token) {
        Intrinsics.j(token, "token");
        return "";
    }

    @Override // Gs.d
    public retrofit2.d<Unit> f(long chatId) {
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support removeBackupChatLogs() method.");
    }

    @Override // Gs.d
    public void g(ViewStub viewStub) {
        Intrinsics.j(viewStub, "viewStub");
    }

    @Override // Gs.d
    public RegisterPrivateKeyResponse h(long chatId, String privateKey, String pinCode) {
        Intrinsics.j(privateKey, "privateKey");
        Intrinsics.j(pinCode, "pinCode");
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support registerEncryptedPrivateKeyWithPinCode() method.");
    }

    @Override // Gs.d
    public retrofit2.d<List<ContentIdentifier>> i(long chatId, List<ContentIdentifier> contentIdentifiers) {
        Intrinsics.j(contentIdentifiers, "contentIdentifiers");
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support existContentByContentIdentifier() method.");
    }

    @Override // Gs.d
    public void j(com.kakao.talk.activity.d activityResult, C2730t chatRoom, i0 chatLogItem, boolean scrollUpper, boolean ignoreError, boolean isAuto, Context context) {
        Intrinsics.j(activityResult, "activityResult");
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(chatLogItem, "chatLogItem");
        Intrinsics.j(context, "context");
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support restoreLostChatLogs() method.");
    }

    @Override // Gs.d
    public c.a<? extends ViewBindable> k(ViewGroup parent, int bindingType) {
        Intrinsics.j(parent, "parent");
        return new v.b(new View(parent.getContext()), (b.c) null, 2, (DefaultConstructorMarker) null);
    }

    @Override // Gs.d
    public Comparator<Friend> l(long chatroomId) {
        return new Comparator() { // from class: As.v
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return w.G((Friend) obj, (Friend) obj2);
            }
        };
    }

    @Override // Gs.d
    public boolean m(C2928a changeMetaPushDto, long targetChatId) {
        return false;
    }

    @Override // Gs.d
    public boolean n(Intent data) {
        return false;
    }

    @Override // Gs.d
    public boolean o(com.kakao.talk.db.model.chatlog.c chatLog, List<String> tokens) {
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(tokens, "tokens");
        return false;
    }

    @Override // Gs.d
    public void q(Context context, long chatId, Function0<Unit> targetAction) {
        Intrinsics.j(context, "context");
        Intrinsics.j(targetAction, "targetAction");
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support checkStepsForPin() method.");
    }

    @Override // Gs.d
    public void r(WarehouseChatRoomInformationActivity activityResult, C2730t chatRoom, Function0<Unit> reloadSetting) {
        Intrinsics.j(activityResult, "activityResult");
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(reloadSetting, "reloadSetting");
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support restoreAllLostChatLog() method.");
    }

    @Override // Gs.d
    public void s(com.kakao.talk.activity.d activityResult, Function1<? super String, Unit> onFinished) {
        Intrinsics.j(activityResult, "activityResult");
        Intrinsics.j(onFinished, "onFinished");
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support getPrivateKeyForStartQuickChat() method.");
    }

    @Override // Gs.d
    public void t(C2730t chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
    }

    @Override // Gs.d
    public void u(long chatroomId, long[] userIds, Function1<? super List<PrivateKeyInfo>, Unit> onFinished) {
        Intrinsics.j(userIds, "userIds");
        Intrinsics.j(onFinished, "onFinished");
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support getPrivateKeyForAddChatMember() method.");
    }

    @Override // Gs.d
    public boolean v(Intent data) {
        return false;
    }

    @Override // Gs.d
    public Pair<Boolean, Boolean> w(com.kakao.talk.db.model.chatlog.c chatLog, int position) {
        Intrinsics.j(chatLog, "chatLog");
        Boolean bool = Boolean.FALSE;
        return new Pair<>(bool, bool);
    }

    @Override // Gs.d
    public Object x(long j, double d, double d2, Continuation<? super String> continuation) {
        return "";
    }

    @Override // Gs.d
    public Object y(com.kakao.talk.db.model.chatlog.c cVar, int i, Continuation<? super Pair<Boolean, Boolean>> continuation) {
        return new Pair(Boxing.a(false), Boxing.a(false));
    }

    @Override // Gs.d
    public boolean z(long chatId, String pinCode) {
        Intrinsics.j(pinCode, "pinCode");
        throw new UnsupportedOperationException("DummyWarehouseUtils does not support deletePinCode() method.");
    }

    @Override // Gs.d
    public void p() {
    }
}
