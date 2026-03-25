package ry0;

import L00.Y0;
import Sz0.t;
import com.kakao.talk.openlink.db.model.OpenLink;
import hN.q;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.C1089n;

/* JADX INFO: renamed from: hp.Q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomSearchResult.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\f\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\bB)\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\b\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\f\u0010\u000b¨\u0006\u000e"}, d2 = {"Lhp/Q0;", "", "", "title", "message", "subStatus", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "a", "Ljava/lang/CharSequence;", "c", "()Ljava/lang/CharSequence;", "b", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2618Q0 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CharSequence title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CharSequence message;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final CharSequence subStatus;

    /* JADX INFO: renamed from: hp.Q0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomSearchResult.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\fJ)\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lhp/Q0$a;", "", "<init>", "()V", "Lhp/t;", "chatRoom", "", "searchString", "", "enableFilteredTextColor", "Lhp/Q0;", "b", "(Lhp/t;Ljava/lang/String;Z)Lhp/Q0;", "chatTitle", "chatMessage", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lhp/Q0;", "a", "friendName", "", "f", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/CharSequence;", "d", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C2618Q0 a(C2730t chatRoom, String searchString, boolean enableFilteredTextColor) {
            CharSequence charSequenceF;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            OpenLink openLinkC = q.y().c(chatRoom.getLinkId());
            if (openLinkC != null) {
                if (Intrinsics.e(chatRoom.w1(), openLinkC.getName())) {
                    Companion companion = C2618Q0.INSTANCE;
                    String strW1 = chatRoom.w1();
                    if (strW1 == null) {
                        strW1 = "";
                    }
                    charSequenceF = companion.f(strW1, searchString, enableFilteredTextColor);
                } else {
                    String name = openLinkC.getName();
                    objectRef.C = name != null ? C2618Q0.INSTANCE.f(name, searchString, enableFilteredTextColor) : null;
                    charSequenceF = null;
                }
                if (charSequenceF != null || objectRef.C != null) {
                    return new C2618Q0(charSequenceF, null, (CharSequence) objectRef.C);
                }
                Companion companion2 = C2618Q0.INSTANCE;
                String strW12 = chatRoom.w1();
                CharSequence charSequenceF2 = companion2.f(strW12 != null ? strW12 : "", searchString, enableFilteredTextColor);
                if (charSequenceF2 != null) {
                    if (!Intrinsics.e(chatRoom.w1(), openLinkC.getName())) {
                        objectRef.C = openLinkC.getName();
                    }
                    return new C2618Q0(charSequenceF2, null, (CharSequence) objectRef.C);
                }
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00df  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final ry0.C2618Q0 b(ry0.C2730t r10, java.lang.String r11, boolean r12) {
            /*
                Method dump skipped, instruction units count: 239
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2618Q0.Companion.b(hp.t, java.lang.String, boolean):hp.Q0");
        }

        public final C2618Q0 c(String chatTitle, String chatMessage, String searchString, boolean enableFilteredTextColor) {
            Intrinsics.j(chatTitle, "chatTitle");
            Intrinsics.j(chatMessage, "chatMessage");
            Intrinsics.j(searchString, "searchString");
            CharSequence charSequenceF = chatTitle.length() > 0 ? f(chatTitle, searchString, enableFilteredTextColor) : null;
            CharSequence charSequenceF2 = chatMessage.length() > 0 ? f(chatMessage, searchString, enableFilteredTextColor) : null;
            if (charSequenceF == null && charSequenceF2 == null) {
                return null;
            }
            return new C2618Q0(charSequenceF, charSequenceF2, null, 4, null);
        }

        public final CharSequence d(String friendName, String searchString, boolean enableFilteredTextColor) {
            String strE = e(friendName, searchString);
            if (strE == null) {
                String strE2 = t.E(friendName, ' ');
                Intrinsics.i(strE2, "remove(...)");
                String strE3 = t.E(searchString, ' ');
                Intrinsics.i(strE3, "remove(...)");
                if (e(strE2, strE3) == null) {
                    return null;
                }
            } else if (enableFilteredTextColor) {
                return Y0.n(friendName, strE, 2131099839);
            }
            return friendName;
        }

        public final String e(String friendName, String searchString) {
            String strM = C1089n.m(friendName);
            if (strM == null || !StringsKt__StringsKt.f0(strM, searchString, false, 2, (Object) null)) {
                if (t.d(friendName, searchString)) {
                    return searchString;
                }
                return null;
            }
            int iW0 = StringsKt__StringsKt.w0(strM, searchString, 0, false, 6, (Object) null);
            String strSubstring = friendName.substring(iW0, searchString.length() + iW0);
            Intrinsics.i(strSubstring, "substring(...)");
            return strSubstring;
        }

        public final CharSequence f(String friendName, String searchString, boolean enableFilteredTextColor) {
            CharSequence charSequenceD = d(friendName, searchString, enableFilteredTextColor);
            if (charSequenceD != null && charSequenceD.length() != 0) {
                return charSequenceD;
            }
            Locale locale = Locale.getDefault();
            Intrinsics.i(locale, "getDefault(...)");
            String lowerCase = searchString.toLowerCase(locale);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
            return (StringsKt__StringsKt.f0(friendName, lowerCase, false, 2, (Object) null) || C1089n.D(friendName, searchString)) ? friendName : charSequenceD;
        }

        public Companion() {
        }
    }

    @JvmOverloads
    public C2618Q0(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.title = charSequence;
        this.message = charSequence2;
        this.subStatus = charSequence3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CharSequence getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CharSequence getSubStatus() {
        return this.subStatus;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    public /* synthetic */ C2618Q0(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, charSequence2, (i & 4) != 0 ? null : charSequence3);
    }
}
