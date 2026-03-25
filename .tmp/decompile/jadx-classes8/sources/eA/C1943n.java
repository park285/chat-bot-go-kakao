package eA;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: eA.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatThreadDetailEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u000eB=\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"LeA/n;", "LUp/a;", "", "type", "", "chatRoomId", "threadId", "", "any", "Lkotlin/Function0;", "", "callbackAction", "<init>", "(IJJLjava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "a", "I", "()I", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "c", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "d", "Ljava/lang/Long;", "()Ljava/lang/Long;", "setChatRoomId", "(Ljava/lang/Long;)V", "e", "setThreadId", "f", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1943n extends Up.a {
    public static final int g = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object any;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function0<Unit> callbackAction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Long chatRoomId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Long threadId;

    public C1943n(int i, long j, long j2, Object obj, Function0<Unit> function0) {
        this.type = i;
        this.chatRoomId = Long.valueOf(j);
        this.threadId = Long.valueOf(j2);
        this.any = obj;
        this.callbackAction = function0;
    }

    @Override // Up.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public Object getAny() {
        return this.any;
    }

    public final Function0<Unit> c() {
        return this.callbackAction;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getChatRoomId() {
        return this.chatRoomId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getThreadId() {
        return this.threadId;
    }

    public /* synthetic */ C1943n(int i, long j, long j2, Object obj, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, j2, obj, (i2 & 16) != 0 ? null : function0);
    }
}
