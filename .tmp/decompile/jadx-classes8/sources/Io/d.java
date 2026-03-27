package Io;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;

/* JADX INFO: compiled from: SpoilerSpanOptions.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"LIo/d;", "", "<init>", "()V", "a", "b", "LIo/d$a;", "LIo/d$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class d {

    /* JADX INFO: renamed from: Io.d$a, reason: from toString */
    /* JADX INFO: compiled from: SpoilerSpanOptions.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u001c\u0010 R)\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, d2 = {"LIo/d$a;", "LIo/d;", "Lhp/t;", "chatRoom", "", "chatLogId", "LOp/c;", "chatMessageType", "Lkotlin/Function2;", "", "", "onClick", "<init>", "(Lhp/t;JLOp/c;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lhp/t;", "c", "()Lhp/t;", "b", "J", "()J", "LOp/c;", "()LOp/c;", "d", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Bubble extends d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final C2730t chatRoom;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long chatLogId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Op.c chatMessageType;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final Function2<Long, Integer, Unit> onClick;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Bubble(C2730t c2730t, long j, Op.c cVar, Function2<? super Long, ? super Integer, Unit> function2) {
            super(null);
            Intrinsics.j(c2730t, "chatRoom");
            Intrinsics.j(cVar, "chatMessageType");
            Intrinsics.j(function2, "onClick");
            this.chatRoom = c2730t;
            this.chatLogId = j;
            this.chatMessageType = cVar;
            this.onClick = function2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getChatLogId() {
            return this.chatLogId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Op.c getChatMessageType() {
            return this.chatMessageType;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final C2730t getChatRoom() {
            return this.chatRoom;
        }

        public final Function2<Long, Integer, Unit> d() {
            return this.onClick;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bubble)) {
                return false;
            }
            Bubble bubble = (Bubble) other;
            return Intrinsics.e(this.chatRoom, bubble.chatRoom) && this.chatLogId == bubble.chatLogId && this.chatMessageType == bubble.chatMessageType && Intrinsics.e(this.onClick, bubble.onClick);
        }

        public int hashCode() {
            return (((((this.chatRoom.hashCode() * 31) + Long.hashCode(this.chatLogId)) * 31) + this.chatMessageType.hashCode()) * 31) + this.onClick.hashCode();
        }

        public String toString() {
            return "Bubble(chatRoom=" + this.chatRoom + ", chatLogId=" + this.chatLogId + ", chatMessageType=" + this.chatMessageType + ", onClick=" + this.onClick + ")";
        }
    }

    /* JADX INFO: renamed from: Io.d$b, reason: from toString */
    /* JADX INFO: compiled from: SpoilerSpanOptions.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LIo/d$b;", "LIo/d;", "Lkotlin/Function1;", "", "", "onClick", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LongMessage extends d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Function1<Integer, Unit> onClick;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LongMessage(Function1<? super Integer, Unit> function1) {
            super(null);
            Intrinsics.j(function1, "onClick");
            this.onClick = function1;
        }

        public final Function1<Integer, Unit> a() {
            return this.onClick;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LongMessage) && Intrinsics.e(this.onClick, ((LongMessage) other).onClick);
        }

        public int hashCode() {
            return this.onClick.hashCode();
        }

        public String toString() {
            return "LongMessage(onClick=" + this.onClick + ")";
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public d() {
    }
}
