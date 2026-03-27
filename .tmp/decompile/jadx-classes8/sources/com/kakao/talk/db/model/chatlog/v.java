package com.kakao.talk.db.model.chatlog;

import Ry0.e;
import android.content.res.Resources;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import com.kakao.talk.db.model.chatlog.v;
import java.util.List;
import jp.C2844b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.C0989d;
import ry0.C2730t;

/* JADX INFO: compiled from: SearchChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0018\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/v;", "Lcom/kakao/talk/db/model/chatlog/c;", "<init>", "()V", "", "B", "()Ljava/lang/String;", "", "narrative", "maskSpoiler", "G0", "(ZZ)Ljava/lang/String;", "", "x0", "Lhp/t;", "chatRoom", "w2", "(Lhp/t;)Ljava/lang/String;", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "value", "i2", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "y2", "()Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachments", "z2", "()Z", "isForwardable", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class v extends c {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public ShareMessageAttachment shareMessageAttachments;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SearchChatLog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/v$a;", "", "", "label", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "Companion", "a", "LIST", "IMAGE", "DEFAULT", "VCLIP", "MEDIA", "SIMPLE", "WEATHER", "BRAND", "RANK", "LUCKY", "MOVIE", "SPORTS", "MUSIC", "VOTE", "GAME", "OPENGAME", "UNDEFINED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private String label;
        public static final a LIST = new a("LIST", 0, "list");
        public static final a IMAGE = new a("IMAGE", 1, "image");
        public static final a DEFAULT = new a("DEFAULT", 2, "default");
        public static final a VCLIP = new a("VCLIP", 3, "vclip");
        public static final a MEDIA = new a("MEDIA", 4, "media");
        public static final a SIMPLE = new a("SIMPLE", 5, "simple");
        public static final a WEATHER = new a("WEATHER", 6, "weather");
        public static final a BRAND = new a("BRAND", 7, "brand");
        public static final a RANK = new a("RANK", 8, "rank");
        public static final a LUCKY = new a("LUCKY", 9, "lucky");
        public static final a MOVIE = new a("MOVIE", 10, "movie");
        public static final a SPORTS = new a("SPORTS", 11, "sports");
        public static final a MUSIC = new a("MUSIC", 12, "music");
        public static final a VOTE = new a("VOTE", 13, "vote");
        public static final a GAME = new a("GAME", 14, "game");
        public static final a OPENGAME = new a("OPENGAME", 15, "opengame");
        public static final a UNDEFINED = new a("UNDEFINED", 16, "undefined");

        /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.v$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: SearchChatLog.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/v$a$a;", "", "<init>", "()V", "", "label", "Lcom/kakao/talk/db/model/chatlog/v$a;", "a", "(Ljava/lang/String;)Lcom/kakao/talk/db/model/chatlog/v$a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(String label) {
                for (a aVar : a.values()) {
                    if (Intrinsics.e(aVar.getLabel(), label)) {
                        return aVar;
                    }
                }
                return a.DEFAULT;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{LIST, IMAGE, DEFAULT, VCLIP, MEDIA, SIMPLE, WEATHER, BRAND, RANK, LUCKY, MOVIE, SPORTS, MUSIC, VOTE, GAME, OPENGAME, UNDEFINED};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
            INSTANCE = new Companion(null);
        }

        private a(String str, int i, String str2) {
            this.label = str2;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final String getLabel() {
            return this.label;
        }

        public final void setLabel(String str) {
            Intrinsics.j(str, "<set-?>");
            this.label = str;
        }
    }

    public static final Unit x2(Ry0.e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        return Unit.a;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String B() {
        ShareMessageAttachment shareMessageAttachment = this.shareMessageAttachments;
        if (shareMessageAttachment != null) {
            String str = "#" + shareMessageAttachment.getQueryKeyword();
            if (str != null) {
                return str;
            }
        }
        return super.B();
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public String G0(boolean narrative, boolean maskSpoiler) {
        ShareMessageAttachment shareMessageAttachment = this.shareMessageAttachments;
        if (shareMessageAttachment != null) {
            String str = "#" + shareMessageAttachment.getQueryKeyword();
            try {
                str = App.I.a().getString(2132021166) + ": " + str;
            } catch (Resources.NotFoundException unused) {
            }
            if (str != null) {
                return str;
            }
        }
        return super.G0(narrative, maskSpoiler);
    }

    public final String w2(C2730t chatRoom) {
        List<SearchResultBody> listD;
        SearchResultBody searchResultBody;
        List<SearchResultBody> listD2;
        SearchResultBody searchResultBody2;
        StringBuilder sb = new StringBuilder("{R:");
        if (chatRoom == null) {
            String string = sb.toString();
            Intrinsics.i(string, "toString(...)");
            return string;
        }
        if (C2844b.p(chatRoom.y1())) {
            ShareMessageAttachment shareMessageAttachment = this.shareMessageAttachments;
            if (shareMessageAttachment != null && (listD2 = shareMessageAttachment.d()) != null && (searchResultBody2 = listD2.get(0)) != null) {
                searchResultBody2.F(Ry0.k.c(String.valueOf(C0989d.a(Kp.b.a).getUserId())));
            }
        } else {
            ShareMessageAttachment shareMessageAttachment2 = this.shareMessageAttachments;
            if (shareMessageAttachment2 != null && (listD = shareMessageAttachment2.d()) != null && (searchResultBody = listD.get(0)) != null) {
                searchResultBody.F(Ry0.k.b(Long.valueOf(C0989d.a(Kp.b.a).getUserId())));
            }
        }
        Ry0.b bVarB = Ry0.w.b((Ry0.b) null, new Function1() { // from class: hs.m0
            public final Object invoke(Object obj) {
                return v.x2((e) obj);
            }
        }, 1, (Object) null);
        My0.p pVarU = Ny0.a.u(Ny0.a.h(SearchResultBody.INSTANCE.serializer()));
        ShareMessageAttachment shareMessageAttachment3 = this.shareMessageAttachments;
        sb.append(bVarB.b(pVarU, shareMessageAttachment3 != null ? shareMessageAttachment3.d() : null));
        sb.append("}");
        String string2 = sb.toString();
        Intrinsics.i(string2, "toString(...)");
        return string2;
    }

    @Override // com.kakao.talk.db.model.chatlog.c
    public void x0() {
        String attachment = getAttachment();
        if (attachment != null) {
            this.shareMessageAttachments = ShareMessageAttachment.INSTANCE.b(attachment);
        }
    }

    /* JADX INFO: renamed from: y2, reason: from getter */
    public final ShareMessageAttachment getShareMessageAttachments() {
        return this.shareMessageAttachments;
    }

    public final boolean z2() {
        ShareMessageAttachment shareMessageAttachment = this.shareMessageAttachments;
        return (shareMessageAttachment == null || shareMessageAttachment.k() == a.LUCKY || shareMessageAttachment.k() == a.GAME || shareMessageAttachment.k() == a.OPENGAME) ? false : true;
    }
}
