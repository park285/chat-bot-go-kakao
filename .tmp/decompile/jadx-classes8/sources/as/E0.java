package as;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TalkChannelDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b5\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0097@¢\u0006\u0004\b\b\u0010\tJ$\u0010\u000b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0004\"\u00020\nH\u0097@¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000e\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u0004\"\u00020\rH\u0097@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0011\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0004\"\u00020\u0010H\u0097@¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0019\u001a\u00020\u00072\n\u0010\u0018\u001a\u00020\u0016\"\u00020\u0017H§@¢\u0006\u0004\b\u0019\u0010\u001aJ$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bH\u0097@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bH'¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u001b0 H'¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bH'¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u001b0 H'¢\u0006\u0004\b&\u0010#J\u001b\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001b0 H'¢\u0006\u0004\b'\u0010#J\u001b\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001b0 H'¢\u0006\u0004\b(\u0010#J!\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u001b2\n\u0010\u0018\u001a\u00020\u0016\"\u00020\u0017H'¢\u0006\u0004\b*\u0010+J#\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bH'¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u0004\u0018\u00010\u00172\u0006\u0010/\u001a\u00020\u0017H'¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u0004\u0018\u0001032\u0006\u00102\u001a\u00020\u0017H'¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u0004\u0018\u00010\u00172\u0006\u0010/\u001a\u00020\u0017H'¢\u0006\u0004\b6\u00101J*\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017082\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bH§@¢\u0006\u0004\b9\u0010\u001dJ$\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bH§@¢\u0006\u0004\b:\u0010\u001dJ\u0019\u0010;\u001a\u0004\u0018\u0001032\u0006\u00102\u001a\u00020\u0017H'¢\u0006\u0004\b;\u00105J#\u0010<\u001a\b\u0012\u0004\u0012\u0002030\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bH'¢\u0006\u0004\b<\u0010.J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u0002030\u001bH§@¢\u0006\u0004\b=\u0010>J\u0016\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bH§@¢\u0006\u0004\b?\u0010>J\u0015\u0010@\u001a\b\u0012\u0004\u0012\u0002030\u001bH'¢\u0006\u0004\b@\u0010%J\"\u0010A\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\n\u0010\u0018\u001a\u00020\u0016\"\u00020\u0017H§@¢\u0006\u0004\bA\u0010\u001aJ#\u0010B\u001a\b\u0012\u0004\u0012\u0002030\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bH'¢\u0006\u0004\bB\u0010.J+\u0010F\u001a\u00020\u00072\f\u0010D\u001a\b\u0012\u0004\u0012\u0002030C2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00170CH\u0017¢\u0006\u0004\bF\u0010GJ#\u0010I\u001a\u00020\u00072\u0012\u0010H\u001a\n\u0012\u0006\b\u0001\u0012\u0002030\u0004\"\u000203H'¢\u0006\u0004\bI\u0010JJ$\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bH§@¢\u0006\u0004\bK\u0010\u001dJ\u0017\u0010M\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u0017H'¢\u0006\u0004\bM\u0010NJ&\u0010Q\u001a\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\u0006\u0010P\u001a\u00020OH§@¢\u0006\u0004\bQ\u0010RJ&\u0010T\u001a\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\u0006\u0010S\u001a\u00020\u0017H§@¢\u0006\u0004\bT\u0010UJ!\u0010X\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\b\u0010W\u001a\u0004\u0018\u00010VH'¢\u0006\u0004\bX\u0010YJ \u0010[\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\u0006\u0010Z\u001a\u00020OH§@¢\u0006\u0004\b[\u0010\\J!\u0010^\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\b\u0010]\u001a\u0004\u0018\u00010VH'¢\u0006\u0004\b^\u0010YJ \u0010`\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\u0006\u0010_\u001a\u00020OH§@¢\u0006\u0004\b`\u0010\\J&\u0010b\u001a\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b2\u0006\u0010a\u001a\u00020\u0017H§@¢\u0006\u0004\bb\u0010UJ!\u0010d\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\b\u0010c\u001a\u0004\u0018\u00010VH'¢\u0006\u0004\bd\u0010YJ!\u0010f\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\b\u0010e\u001a\u0004\u0018\u00010VH'¢\u0006\u0004\bf\u0010YJ$\u0010g\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0004\"\u00020\nH\u0097@¢\u0006\u0004\bg\u0010\fJ$\u0010h\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u0004\"\u00020\rH\u0097@¢\u0006\u0004\bh\u0010\u000fJ \u0010j\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\u0006\u0010i\u001a\u00020VH§@¢\u0006\u0004\bj\u0010kJ\"\u0010l\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\b\u0010e\u001a\u0004\u0018\u00010VH§@¢\u0006\u0004\bl\u0010kJ\"\u0010n\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\b\u0010m\u001a\u0004\u0018\u00010VH§@¢\u0006\u0004\bn\u0010kJ \u0010p\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\u0006\u0010o\u001a\u00020\u0017H§@¢\u0006\u0004\bp\u0010qJ#\u0010r\u001a\u00020\u00072\u0012\u0010H\u001a\n\u0012\u0006\b\u0001\u0012\u0002030\u0004\"\u000203H'¢\u0006\u0004\br\u0010JJ$\u0010s\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0097@¢\u0006\u0004\bs\u0010\tJ$\u0010t\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0004\"\u00020\u0010H\u0097@¢\u0006\u0004\bt\u0010\u0012Jd\u0010z\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00172\u0006\u0010u\u001a\u00020\u00132\u0006\u0010v\u001a\u00020\u00132\u0006\u0010w\u001a\u00020O2\u0006\u0010i\u001a\u00020V2\b\u0010x\u001a\u0004\u0018\u00010V2\u0006\u0010y\u001a\u00020O2\b\u0010m\u001a\u0004\u0018\u00010V2\u0006\u0010o\u001a\u00020\u0017H§@¢\u0006\u0004\bz\u0010{JÓ\u0001\u0010\u0086\u0001\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00172\u0006\u0010u\u001a\u00020\u00132\u0006\u0010v\u001a\u00020\u00132\u0006\u0010w\u001a\u00020O2\b\u00100\u001a\u0004\u0018\u00010V2\u0006\u0010i\u001a\u00020V2\b\u0010|\u001a\u0004\u0018\u00010V2\u0006\u0010}\u001a\u00020\u00172\b\u0010e\u001a\u0004\u0018\u00010V2\b\u0010]\u001a\u0004\u0018\u00010V2\b\u0010c\u001a\u0004\u0018\u00010V2\b\u0010~\u001a\u0004\u0018\u00010V2\b\u0010\u007f\u001a\u0004\u0018\u00010\u00172\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010V2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010V2\u0007\u0010\u0082\u0001\u001a\u00020O2\u0007\u0010\u0083\u0001\u001a\u00020O2\u0006\u0010y\u001a\u00020O2\u0007\u0010\u0084\u0001\u001a\u00020O2\u0007\u0010\u0085\u0001\u001a\u00020\u0013H§@¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J!\u0010\u0089\u0001\u001a\u00020\u00072\r\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\u001bH§@¢\u0006\u0005\b\u0089\u0001\u0010\u001dJ$\u0010\u008a\u0001\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00172\b\u00100\u001a\u0004\u0018\u00010VH§@¢\u0006\u0005\b\u008a\u0001\u0010k¨\u0006\u008b\u0001"}, d2 = {"Las/E0;", "", "<init>", "()V", "", "LQA/f;", "models", "", "a", "([LQA/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQA/h;", "g", "([LQA/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQA/g;", "e", "([LQA/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQA/i;", "b", "([LQA/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "i", "()I", "", "", "ids", "j", "([JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "l", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Ljava/util/List;)V", "Luy0/g;", "Las/N;", "n", "()Luy0/g;", "p", "()Ljava/util/List;", "r", "q", "o", "Las/M;", "s", "([J)Ljava/util/List;", "Las/b0;", "u", "(Ljava/util/List;)Ljava/util/List;", "accountId", "v", "(J)Ljava/lang/Long;", "id", "Lcs/p;", "w", "(J)Lcs/p;", "x", "accountIds", "", "y", "z", "A", "B", "C", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "D", "E", "F", "G", "", "updateFriends", "removeFriendIds", "H", "(Ljava/util/Collection;Ljava/util/Collection;)V", "friendEntity", "I", "([Lcs/p;)V", "t", "stamp", "J", "(J)V", "", "brandNew", "K", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timeStamp", "M", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ext", "N", "(JLjava/lang/String;)V", "isFavorite", "O", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fullProfileImageUrl", "P", "isHidden", "Q", "newBadgeSeenAt", "S", "originalProfileImageUrl", "U", "profileImageUrl", "V", "b0", "a0", "nickName", "T", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "involvedChatIds", "R", "chatId", "L", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d0", "Z", "c0", "userType", "relation", "suspended", "accessPermit", "suspectedImpostor", "Y", "(JJIIZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "statusMessage", "screenToken", "phoneNumber", "directChatId", "uuid", "friendNickName", "favorite", "hidden", "purged", "enc", "X", "(JJIIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;ZZZZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userIds", "i0", "j0", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class E0 {

    /* JADX INFO: compiled from: TalkChannelDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.TalkChannelDao", f = "TalkChannelDao.kt", l = {29, 68}, m = "addOrUpdateTalkChannel$suspendImpl")
    public static final class a extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return E0.c(E0.this, null, this);
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.TalkChannelDao", f = "TalkChannelDao.kt", l = {135, 167}, m = "addOrUpdateTalkChannel$suspendImpl")
    public static final class b extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return E0.d(E0.this, null, this);
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.TalkChannelDao", f = "TalkChannelDao.kt", l = {105, 129}, m = "addOrUpdateTalkChannelFromChatData$suspendImpl")
    public static final class c extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return E0.f(E0.this, null, this);
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.TalkChannelDao", f = "TalkChannelDao.kt", l = {74, 99}, m = "addOrUpdateTalkChannelFromChatInfo$suspendImpl")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return E0.h(E0.this, null, this);
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.TalkChannelDao", f = "TalkChannelDao.kt", l = {180, 182}, m = "deleteTalkChannelsIfNotInvolvedChat$suspendImpl")
    public static final class e extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return E0.m(E0.this, null, this);
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.TalkChannelDao", f = "TalkChannelDao.kt", l = {479, 480, 481, 483}, m = "updateTalkChannel$suspendImpl")
    public static final class f extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public int F;
        public int G;
        public /* synthetic */ Object H;
        public int J;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.H = obj;
            this.J |= Integer.MIN_VALUE;
            return E0.g0(E0.this, null, this);
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.TalkChannelDao", f = "TalkChannelDao.kt", l = {491, 492, 493}, m = "updateTalkChannel$suspendImpl")
    public static final class g extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public int F;
        public int G;
        public /* synthetic */ Object H;
        public int J;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.H = obj;
            this.J |= Integer.MIN_VALUE;
            return E0.f0(E0.this, null, this);
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.TalkChannelDao", f = "TalkChannelDao.kt", l = {538}, m = "updateTalkChannel$suspendImpl")
    public static final class h extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public int F;
        public int G;
        public /* synthetic */ Object H;
        public int J;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.H = obj;
            this.J |= Integer.MIN_VALUE;
            return E0.e0(E0.this, null, this);
        }
    }

    /* JADX INFO: compiled from: TalkChannelDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.TalkChannelDao", f = "TalkChannelDao.kt", l = {571, 593}, m = "updateTalkChannel$suspendImpl")
    public static final class i extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public int F;
        public int G;
        public /* synthetic */ Object H;
        public int J;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.H = obj;
            this.J |= Integer.MIN_VALUE;
            return E0.h0(E0.this, null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0180, code lost:
    
        if (r0.Z(r1, r3) == r4) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object c(as.E0 r62, QA.f[] r63, kotlin.coroutines.Continuation<? super kotlin.Unit> r64) {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: as.E0.c(as.E0, QA.f[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0180, code lost:
    
        if (r0.c0(r1, r3) == r4) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object d(as.E0 r62, QA.i[] r63, kotlin.coroutines.Continuation<? super kotlin.Unit> r64) {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: as.E0.d(as.E0, QA.i[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00c5 -> B:20:0x00c7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object e0(as.E0 r33, QA.f[] r34, kotlin.coroutines.Continuation<? super kotlin.Unit> r35) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: as.E0.e0(as.E0, QA.f[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x014b, code lost:
    
        if (r0.a0(r1, r3) == r4) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object f(as.E0 r60, QA.g[] r61, kotlin.coroutines.Continuation<? super kotlin.Unit> r62) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: as.E0.f(as.E0, QA.g[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058 A[PHI: r0 r2 r6 r7 r13 r14
      0x0058: PHI (r0v3 as.E0$g) = (r0v7 as.E0$g), (r0v2 as.E0$g) binds: [B:26:0x00b4, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r2v2 QA.g) = (r2v3 QA.g), (r2v10 QA.g) binds: [B:26:0x00b4, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r6v0 QA.g[]) = (r6v2 QA.g[]), (r6v9 QA.g[]) binds: [B:26:0x00b4, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r7v0 as.E0) = (r7v2 as.E0), (r7v9 as.E0) binds: [B:26:0x00b4, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r13v2 int) = (r13v3 int), (r13v8 int) binds: [B:26:0x00b4, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r14v2 int) = (r14v3 int), (r14v9 int) binds: [B:26:0x00b4, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00d3 -> B:32:0x00d4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object f0(as.E0 r13, QA.g[] r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: as.E0.f0(as.E0, QA.g[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0075 A[PHI: r1 r2 r4 r9 r10 r11
      0x0075: PHI (r1v4 as.E0$f) = (r1v6 as.E0$f), (r1v2 as.E0$f) binds: [B:28:0x00cf, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r2v4 int) = (r2v5 int), (r2v12 int) binds: [B:28:0x00cf, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r4v3 int) = (r4v4 int), (r4v12 int) binds: [B:28:0x00cf, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r9v5 QA.h) = (r9v6 QA.h), (r9v16 QA.h) binds: [B:28:0x00cf, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r10v2 QA.h[]) = (r10v3 QA.h[]), (r10v10 QA.h[]) binds: [B:28:0x00cf, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r11v1 as.E0) = (r11v3 as.E0), (r11v10 as.E0) binds: [B:28:0x00cf, B:18:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x011e -> B:40:0x0120). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0124 -> B:42:0x0127). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object g0(as.E0 r19, QA.h[] r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: as.E0.g0(as.E0, QA.h[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0158, code lost:
    
        if (r0.b0(r1, r3) == r4) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object h(as.E0 r61, QA.h[] r62, kotlin.coroutines.Continuation<? super kotlin.Unit> r63) {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: as.E0.h(as.E0, QA.h[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0104 -> B:38:0x012c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x012a -> B:37:0x012b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object h0(as.E0 r23, QA.i[] r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: as.E0.h0(as.E0, QA.i[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object m(as.E0 r5, java.util.List<java.lang.Long> r6, kotlin.coroutines.Continuation<? super java.util.List<java.lang.Long>> r7) {
        /*
            boolean r0 = r7 instanceof as.E0.e
            if (r0 == 0) goto L13
            r0 = r7
            as.E0$e r0 = (as.E0.e) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            as.E0$e r0 = new as.E0$e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.C
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.b(r7)
            return r5
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            java.lang.Object r5 = r0.C
            as.E0 r5 = (as.E0) r5
            kotlin.ResultKt.b(r7)
            goto L4e
        L40:
            kotlin.ResultKt.b(r7)
            r0.C = r5
            r0.F = r4
            java.lang.Object r7 = r5.z(r6, r0)
            if (r7 != r1) goto L4e
            goto L6c
        L4e:
            java.util.List r7 = (java.util.List) r7
            r6 = r7
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r2 = r6.isEmpty()
            if (r2 != 0) goto L6d
            long[] r6 = kotlin.collections.CollectionsKt.toLongArray(r6)
            int r2 = r6.length
            long[] r6 = java.util.Arrays.copyOf(r6, r2)
            r0.C = r7
            r0.F = r3
            java.lang.Object r5 = r5.j(r6, r0)
            if (r5 != r1) goto L6d
        L6c:
            return r1
        L6d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: as.E0.m(as.E0, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract cs.p A(long id);

    public abstract List<cs.p> B(List<Long> ids);

    public abstract Object C(Continuation<? super List<cs.p>> continuation);

    public abstract Object D(Continuation<? super List<Long>> continuation);

    public abstract List<cs.p> E();

    public abstract Object F(long[] jArr, Continuation<? super List<EncryptedTalkChannel>> continuation);

    public abstract List<cs.p> G(List<Long> ids);

    public void H(Collection<cs.p> updateFriends, Collection<Long> removeFriendIds) {
        Intrinsics.j(updateFriends, "updateFriends");
        Intrinsics.j(removeFriendIds, "removeFriendIds");
        cs.p[] pVarArr = (cs.p[]) updateFriends.toArray(new cs.p[0]);
        I((cs.p[]) Arrays.copyOf(pVarArr, pVarArr.length));
        k(CollectionsKt.toList(removeFriendIds));
    }

    public abstract void I(cs.p... friendEntity);

    public abstract void J(long stamp);

    public abstract Object K(List<Long> list, boolean z, Continuation<? super Unit> continuation);

    public abstract Object L(long j, long j2, Continuation<? super Unit> continuation);

    public abstract Object M(List<Long> list, long j, Continuation<? super Unit> continuation);

    public abstract void N(long id, String ext);

    public abstract Object O(long j, boolean z, Continuation<? super Unit> continuation);

    public abstract void P(long id, String fullProfileImageUrl);

    public abstract Object Q(long j, boolean z, Continuation<? super Unit> continuation);

    public abstract Object R(long j, String str, Continuation<? super Unit> continuation);

    public abstract Object S(List<Long> list, long j, Continuation<? super Unit> continuation);

    public abstract Object T(long j, String str, Continuation<? super Unit> continuation);

    public abstract void U(long id, String originalProfileImageUrl);

    public abstract void V(long id, String profileImageUrl);

    public abstract Object W(long j, String str, Continuation<? super Unit> continuation);

    public abstract Object X(long j, long j2, int i2, int i3, boolean z, String str, String str2, String str3, long j3, String str4, String str5, String str6, String str7, Long l, String str8, String str9, boolean z2, boolean z3, boolean z4, boolean z5, int i4, Continuation<? super Unit> continuation);

    public abstract Object Y(long j, long j2, int i2, int i3, boolean z, String str, String str2, boolean z2, String str3, long j3, Continuation<? super Unit> continuation);

    public Object Z(QA.f[] fVarArr, Continuation<? super Unit> continuation) {
        return e0(this, fVarArr, continuation);
    }

    public Object a(QA.f[] fVarArr, Continuation<? super Unit> continuation) {
        return c(this, fVarArr, continuation);
    }

    public Object a0(QA.g[] gVarArr, Continuation<? super Unit> continuation) {
        return f0(this, gVarArr, continuation);
    }

    public Object b(QA.i[] iVarArr, Continuation<? super Unit> continuation) {
        return d(this, iVarArr, continuation);
    }

    public Object b0(QA.h[] hVarArr, Continuation<? super Unit> continuation) {
        return g0(this, hVarArr, continuation);
    }

    public Object c0(QA.i[] iVarArr, Continuation<? super Unit> continuation) {
        return h0(this, iVarArr, continuation);
    }

    public abstract void d0(cs.p... friendEntity);

    public Object e(QA.g[] gVarArr, Continuation<? super Unit> continuation) {
        return f(this, gVarArr, continuation);
    }

    public Object g(QA.h[] hVarArr, Continuation<? super Unit> continuation) {
        return h(this, hVarArr, continuation);
    }

    public abstract int i();

    public abstract Object i0(List<Long> list, Continuation<? super Unit> continuation);

    public abstract Object j(long[] jArr, Continuation<? super Unit> continuation);

    public abstract Object j0(long j, String str, Continuation<? super Unit> continuation);

    public abstract void k(List<Long> ids);

    public Object l(List<Long> list, Continuation<? super List<Long>> continuation) {
        return m(this, list, continuation);
    }

    public abstract uy0.g<List<EncryptedTalkChannel>> n();

    public abstract uy0.g<List<Long>> o();

    public abstract List<Long> p();

    public abstract uy0.g<List<Long>> q();

    public abstract uy0.g<List<EncryptedTalkChannel>> r();

    public abstract List<EncryptTypeWithId> s(long... ids);

    public abstract Object t(List<Long> list, Continuation<? super List<Long>> continuation);

    public abstract List<InvolvedChatIdsWithId> u(List<Long> ids);

    public abstract Long v(long accountId);

    public abstract cs.p w(long id);

    public abstract Long x(long accountId);

    public abstract Object y(List<Long> list, Continuation<? super Map<Long, Long>> continuation);

    public abstract Object z(List<Long> list, Continuation<? super List<Long>> continuation);
}
