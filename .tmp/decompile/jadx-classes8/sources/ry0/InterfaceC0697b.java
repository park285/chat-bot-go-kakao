package ry0;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Gp.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SendBroadcastUseCase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"LGp/b;", "", "b", "a", "LGp/b$a;", "LGp/b$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC0697b {

    /* JADX INFO: renamed from: Gp.b$a */
    /* JADX INFO: compiled from: SendBroadcastUseCase.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LGp/b$a;", "LGp/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a implements InterfaceC0697b {
        public static final a a = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return -1636445458;
        }

        public String toString() {
            return "Failure";
        }
    }

    /* JADX INFO: renamed from: Gp.b$b, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: SendBroadcastUseCase.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, d2 = {"LGp/b$b;", "LGp/b;", "LGp/e;", "sharedChatType", "", "", "sharedChatRoomIds", "<init>", "(LGp/e;Ljava/util/Set;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LGp/e;", "b", "()LGp/e;", "Ljava/util/Set;", "()Ljava/util/Set;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success implements InterfaceC0697b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final EnumC0700e sharedChatType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Set<Long> sharedChatRoomIds;

        public Success(EnumC0700e enumC0700e, Set<Long> set) {
            Intrinsics.j(enumC0700e, "sharedChatType");
            Intrinsics.j(set, "sharedChatRoomIds");
            this.sharedChatType = enumC0700e;
            this.sharedChatRoomIds = set;
        }

        public final Set<Long> a() {
            return this.sharedChatRoomIds;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final EnumC0700e getSharedChatType() {
            return this.sharedChatType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return this.sharedChatType == success.sharedChatType && Intrinsics.e(this.sharedChatRoomIds, success.sharedChatRoomIds);
        }

        public int hashCode() {
            return (this.sharedChatType.hashCode() * 31) + this.sharedChatRoomIds.hashCode();
        }

        public String toString() {
            return "Success(sharedChatType=" + this.sharedChatType + ", sharedChatRoomIds=" + this.sharedChatRoomIds + ")";
        }
    }
}
