package jp;

import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: renamed from: jp.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomTypeHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b2\"\u0017\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0017\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0017\u0010\b\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003\"\u0017\u0010\n\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0003\"\u0017\u0010\f\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0003\"\u0017\u0010\u000e\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0003\"\u0017\u0010\u0010\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0003\"\u0017\u0010\u0012\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0003\"\u0017\u0010\u0014\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0003\"\u0017\u0010\u0016\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0003\"\u0017\u0010\u0018\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0003\"\u0017\u0010\u001a\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0003\"\u0017\u0010\u001c\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0003\"\u0017\u0010\u001e\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0003\"\u0017\u0010 \u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0003\"\u0017\u0010\"\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b!\u0010\u0003\"\u0017\u0010$\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b#\u0010\u0003\"\u0017\u0010&\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b%\u0010\u0003\"\u0017\u0010(\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b'\u0010\u0003\"\u0017\u0010*\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b)\u0010\u0003\"\u0017\u0010,\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b+\u0010\u0003\"\u0017\u0010.\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b-\u0010\u0003\"\u0017\u00100\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b/\u0010\u0003\"\u0017\u00102\u001a\u00020\u0001*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b1\u0010\u0003¨\u00063"}, d2 = {"Ljp/a;", "", "e", "(Ljp/a;)Z", "isDirectChat", "l", "isMultiChat", "s", "isPlusChat", "u", "isSecretChat", "p", "isOpenChat", "q", "isOpenMultiChat", "h", "isEventChat", "k", "isMemoChat", "a", "isAdChat", "x", "isThreadList", "n", "isNormalChat", "o", "isNormalMultiChat", "m", "isMultiPhotoAvailable", "f", "isDrawerAvailable", "t", "isReactionAvailable", "c", "isChatThreadAvailable", "d", "isCommerceConditionMultiChat", "v", "isSilentChatRoom", "b", "isCallChatRoom", "j", "isKanana", "r", "isPartnerChat", "g", "isDrawerExportChatAvailable", "i", "isExpiringMedia", "w", "isSocialNotification", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName
public final class C2844b {

    /* JADX INFO: renamed from: jp.b$a */
    /* JADX INFO: compiled from: ChatRoomTypeHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC2843a.values().length];
            try {
                iArr[EnumC2843a.NormalDirect.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2843a.SecretDirect.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2843a.PlusDirect.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2843a.OpenDirect.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC2843a.NormalMulti.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC2843a.SecretMulti.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC2843a.OpenMulti.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC2843a.EventRoom.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC2843a.Memo.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC2843a.Ad.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC2843a.ThreadList.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC2843a.PartnerChat.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC2843a.SilentChatRoom.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC2843a.CallItem.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC2843a.Kanana.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC2843a.ExpiringMedia.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC2843a.SocialNotification.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            a = iArr;
        }
    }

    public static final boolean a(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 10;
    }

    public static final boolean b(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 14;
    }

    public static final boolean c(EnumC2843a enumC2843a) {
        int i = enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()];
        return i == 1 || i == 7 || i == 9 || i == 4 || i == 5;
    }

    public static final boolean d(EnumC2843a enumC2843a) {
        int i = enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()];
        return i == 5 || i == 7;
    }

    public static final boolean e(EnumC2843a enumC2843a) {
        int i = enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()];
        return i == 1 || i == 2 || i == 3 || i == 4;
    }

    public static final boolean f(EnumC2843a enumC2843a) {
        int i = enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()];
        return i == 1 || i == 3 || i == 5 || i == 9;
    }

    public static final boolean g(EnumC2843a enumC2843a) {
        int i = enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()];
        return i == 1 || i == 5 || i == 9;
    }

    public static final boolean h(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 8;
    }

    public static final boolean i(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 16;
    }

    public static final boolean j(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 15;
    }

    public static final boolean k(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 9;
    }

    public static final boolean l(EnumC2843a enumC2843a) {
        int i = enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()];
        return i == 5 || i == 6 || i == 7;
    }

    public static final boolean m(EnumC2843a enumC2843a) {
        int i = enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()];
        return i == 1 || i == 7 || i == 9 || i == 12 || i == 3 || i == 4 || i == 5;
    }

    public static final boolean n(EnumC2843a enumC2843a) {
        int i = enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()];
        return i == 1 || i == 5;
    }

    public static final boolean o(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 5;
    }

    public static final boolean p(EnumC2843a enumC2843a) {
        int i = enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()];
        return i == 4 || i == 7;
    }

    public static final boolean q(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 7;
    }

    public static final boolean r(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 12;
    }

    public static final boolean s(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 3;
    }

    public static final boolean t(EnumC2843a enumC2843a) {
        int i = enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()];
        return i == 1 || i == 7 || i == 4 || i == 5;
    }

    public static final boolean u(EnumC2843a enumC2843a) {
        int i = enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()];
        return i == 2 || i == 6;
    }

    public static final boolean v(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 13;
    }

    public static final boolean w(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 17;
    }

    public static final boolean x(EnumC2843a enumC2843a) {
        return (enumC2843a == null ? -1 : a.a[enumC2843a.ordinal()]) == 11;
    }
}
