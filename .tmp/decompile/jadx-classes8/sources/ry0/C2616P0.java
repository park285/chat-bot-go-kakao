package ry0;

import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: hp.P0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomListUpdate.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\bB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u0010"}, d2 = {"Lhp/P0;", "", "", "messageUpdated", "Lhp/R0;", "sortType", "<init>", "(ZLhp/R0;)V", "a", "Z", "getMessageUpdated", "()Z", "b", "Lhp/R0;", "()Lhp/R0;", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2616P0 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean messageUpdated;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final EnumC2619R0 sortType;

    /* JADX INFO: renamed from: hp.P0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomListUpdate.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lhp/P0$a;", "", "<init>", "()V", "", "messageUpdated", "Ljp/a;", "chatRoomType", "Lhp/P0;", "b", "(ZLjp/a;)Lhp/P0;", "Lhp/R0;", "sortType", "a", "(ZLhp/R0;)Lhp/P0;", "e", "(Z)Lhp/P0;", "f", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: hp.P0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ChatRoomListUpdate.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0381a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[EnumC2619R0.values().length];
                try {
                    iArr[EnumC2619R0.SORT_CHATROOM.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2619R0.SORT_OPENLINK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ C2616P0 c(Companion companion, boolean z, EnumC2619R0 enumC2619R0, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.a(z, enumC2619R0);
        }

        public static /* synthetic */ C2616P0 d(Companion companion, boolean z, EnumC2843a enumC2843a, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.b(z, enumC2843a);
        }

        public static /* synthetic */ C2616P0 g(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.f(z);
        }

        public static /* synthetic */ C2616P0 i(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.h(z);
        }

        public final C2616P0 a(boolean messageUpdated, EnumC2619R0 sortType) {
            int i = sortType == null ? -1 : C0381a.a[sortType.ordinal()];
            return i != 1 ? i != 2 ? e(messageUpdated) : h(messageUpdated) : f(messageUpdated);
        }

        public final C2616P0 b(boolean messageUpdated, EnumC2843a chatRoomType) {
            return a(messageUpdated, EnumC2619R0.INSTANCE.a(chatRoomType));
        }

        public final C2616P0 e(boolean messageUpdated) {
            return new C2616P0(messageUpdated, EnumC2619R0.SORT_ALL, null);
        }

        public final C2616P0 f(boolean messageUpdated) {
            return new C2616P0(messageUpdated, EnumC2619R0.SORT_CHATROOM, null);
        }

        public final C2616P0 h(boolean messageUpdated) {
            return new C2616P0(messageUpdated, EnumC2619R0.SORT_OPENLINK, null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ C2616P0(boolean z, EnumC2619R0 enumC2619R0, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, enumC2619R0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final EnumC2619R0 getSortType() {
        return this.sortType;
    }

    public C2616P0(boolean z, EnumC2619R0 enumC2619R0) {
        this.messageUpdated = z;
        this.sortType = enumC2619R0;
    }
}
