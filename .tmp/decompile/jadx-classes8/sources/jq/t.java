package jq;

import eq.AbstractC1996l2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProtocolResult.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Ljq/t;", "T", "", "b", "a", "Ljq/t$a;", "Ljq/t$b;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface t<T> {

    /* JADX INFO: renamed from: jq.t$a, reason: from toString */
    /* JADX INFO: compiled from: ProtocolResult.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002:\u0001\bB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ljq/t$a;", "T", "Ljq/t;", "Ljq/t$a$a;", "reason", "<init>", "(Ljq/t$a$a;)V", "Leq/l2$a;", "a", "()Leq/l2$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljq/t$a$a;", "b", "()Ljq/t$a$a;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failure<T> implements t<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final InterfaceC0424a reason;

        /* JADX INFO: renamed from: jq.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtocolResult.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Ljq/t$a$a;", "", "a", "b", "Ljq/t$a$a$a;", "Ljq/t$a$a$b;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public interface InterfaceC0424a {

            /* JADX INFO: renamed from: jq.t$a$a$a, reason: collision with other inner class name and from toString */
            /* JADX INFO: compiled from: ProtocolResult.kt */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljq/t$a$a$a;", "Ljq/t$a$a;", "Leq/l2$a;", "status", "<init>", "(Leq/l2$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Leq/l2$a;", "()Leq/l2$a;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class Error implements InterfaceC0424a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                public final AbstractC1996l2.Error status;

                public Error(AbstractC1996l2.Error error) {
                    Intrinsics.j(error, "status");
                    this.status = error;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final AbstractC1996l2.Error getStatus() {
                    return this.status;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Error) && Intrinsics.e(this.status, ((Error) other).status);
                }

                public int hashCode() {
                    return this.status.hashCode();
                }

                public String toString() {
                    return "Error(status=" + this.status + ")";
                }
            }

            /* JADX INFO: renamed from: jq.t$a$a$b, reason: from toString */
            /* JADX INFO: compiled from: ProtocolResult.kt */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljq/t$a$a$b;", "Ljq/t$a$a;", "Ljq/c;", "type", "<init>", "(Ljq/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljq/c;", "()Ljq/c;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class Invalid implements InterfaceC0424a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                public final c type;

                public Invalid(c cVar) {
                    Intrinsics.j(cVar, "type");
                    this.type = cVar;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final c getType() {
                    return this.type;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Invalid) && this.type == ((Invalid) other).type;
                }

                public int hashCode() {
                    return this.type.hashCode();
                }

                public String toString() {
                    return "Invalid(type=" + this.type + ")";
                }
            }
        }

        public Failure(InterfaceC0424a interfaceC0424a) {
            Intrinsics.j(interfaceC0424a, "reason");
            this.reason = interfaceC0424a;
        }

        public final AbstractC1996l2.Error a() {
            InterfaceC0424a interfaceC0424a = this.reason;
            if (interfaceC0424a instanceof InterfaceC0424a.Error) {
                return ((InterfaceC0424a.Error) interfaceC0424a).getStatus();
            }
            return null;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final InterfaceC0424a getReason() {
            return this.reason;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failure) && Intrinsics.e(this.reason, ((Failure) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Failure(reason=" + this.reason + ")";
        }
    }

    /* JADX INFO: renamed from: jq.t$b, reason: from toString */
    /* JADX INFO: compiled from: ProtocolResult.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljq/t$b;", "T", "Ljq/t;", "data", "<init>", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success<T> implements t<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final T data;

        public Success(T t) {
            this.data = t;
        }

        public final T a() {
            return this.data;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.e(this.data, ((Success) other).data);
        }

        public int hashCode() {
            T t = this.data;
            if (t == null) {
                return 0;
            }
            return t.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.data + ")";
        }
    }
}
