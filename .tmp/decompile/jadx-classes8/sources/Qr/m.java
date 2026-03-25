package Qr;

import iq.EnumC2825b;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: User.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0016\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0014\u0010\u0015\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\nR\u0016\u0010\u0017\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\nR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\nR\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0014\u0010!\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001cR$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00040\"j\b\u0012\u0004\u0012\u00020\u0004`#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\u0082\u0001\u0002'(¨\u0006)"}, d2 = {"LQr/m;", "", "<init>", "()V", "", "f", "()J", "id", "", "h", "()Ljava/lang/String;", "nickname", "c", "contactName", "b", "accountId", "j", "profileImageUrl", "e", "fullProfileImageUrl", "i", "originalProfileImageUrl", "a", "accessPermit", "d", "countryIso", "", "m", "()Z", "isSuspend", "l", "isMemorial", "k", "isDeactivated", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "g", "()Ljava/util/HashSet;", "involvedChatIds", "LQr/m$a;", "LQr/m$b;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class m {
    public static final int a = 0;

    /* JADX INFO: renamed from: Qr.m$a, reason: from toString */
    /* JADX INFO: compiled from: User.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001Bç\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0012j\b\u0012\u0004\u0012\u00020\u0002`\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u000e\u0012\u0006\u0010\u001e\u001a\u00020\u000e\u0012\u0006\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b \u0010!J¢\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\u0018\b\u0002\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0012j\b\u0012\u0004\u0012\u00020\u0002`\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010%R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b1\u0010%R\u001a\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u0010%R\u001a\u0010\b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00102\u001a\u0004\b5\u0010%R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u0010%R\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00102\u001a\u0004\b9\u0010%R\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u0010.\u001a\u0004\b-\u00100R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b:\u0010%R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u00102\u001a\u0004\b4\u0010%R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u0010\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010=\u001a\u0004\b<\u0010?R\u001a\u0010\u0011\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010=\u001a\u0004\b;\u0010?R*\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0012j\b\u0012\u0004\u0012\u00020\u0002`\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b7\u0010BR\u001a\u0010\u0015\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u00102\u001a\u0004\bC\u0010%R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u00102\u001a\u0004\bG\u0010%R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bG\u00102\u001a\u0004\bH\u0010%R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u0010.\u001a\u0004\bI\u00100R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010.\u001a\u0004\bF\u00100R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010.\u001a\u0004\bE\u00100R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010.\u001a\u0004\bJ\u00100R\u0017\u0010\u001d\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bL\u0010=\u001a\u0004\bL\u0010?R\u0017\u0010\u001e\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bM\u0010=\u001a\u0004\bM\u0010?R\u0017\u0010\u001f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bD\u0010=\u001a\u0004\bK\u0010?¨\u0006N"}, d2 = {"LQr/m$a;", "LQr/m;", "", "id", "", "nickname", "contactName", "profileImageUrl", "fullProfileImageUrl", "originalProfileImageUrl", "statusMessage", "accountId", "accessPermit", "countryIso", "", "isSuspend", "isMemorial", "isDeactivated", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "involvedChatIds", "isVerifiedCreator", "friendNickname", "phoneNumber", "phoneticName", "createdAt", "newBadgeUpdatedAt", "newBadgeSeenAt", "screenToken", "isFavorite", "isHidden", "isBrandNew", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZZZLjava/util/HashSet;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJJZZZ)V", "n", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZZZLjava/util/HashSet;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJJZZZ)LQr/m$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "J", "f", "()J", "c", "Ljava/lang/String;", "h", "d", "e", "j", "g", "i", "v", "a", "k", "l", "Z", "m", "()Z", "o", "Ljava/util/HashSet;", "()Ljava/util/HashSet;", "p", "z", "q", "r", "s", "t", "getCreatedAt", "u", "w", "x", "y", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Friend extends m {
        public static final int A = 8;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String nickname;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String contactName;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String profileImageUrl;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final String fullProfileImageUrl;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final String originalProfileImageUrl;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final String statusMessage;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long accountId;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final String accessPermit;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final String countryIso;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final boolean isSuspend;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final boolean isMemorial;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final boolean isDeactivated;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final HashSet<Long> involvedChatIds;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final boolean isVerifiedCreator;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        public final String friendNickname;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        public final String phoneNumber;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
        public final String phoneticName;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
        public final long createdAt;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
        public final long newBadgeUpdatedAt;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
        public final long newBadgeSeenAt;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
        public final long screenToken;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
        public final boolean isFavorite;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
        public final boolean isHidden;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
        public final boolean isBrandNew;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Friend(long j, String str, String str2, String str3, String str4, String str5, String str6, long j2, String str7, String str8, boolean z, boolean z2, boolean z3, HashSet<Long> hashSet, boolean z4, String str9, String str10, String str11, long j3, long j4, long j5, long j6, boolean z5, boolean z6, boolean z7) {
            super(null);
            Intrinsics.j(str, "nickname");
            Intrinsics.j(str3, "profileImageUrl");
            Intrinsics.j(str4, "fullProfileImageUrl");
            Intrinsics.j(str5, "originalProfileImageUrl");
            Intrinsics.j(str6, "statusMessage");
            Intrinsics.j(hashSet, "involvedChatIds");
            Intrinsics.j(str9, "friendNickname");
            Intrinsics.j(str10, "phoneNumber");
            this.id = j;
            this.nickname = str;
            this.contactName = str2;
            this.profileImageUrl = str3;
            this.fullProfileImageUrl = str4;
            this.originalProfileImageUrl = str5;
            this.statusMessage = str6;
            this.accountId = j2;
            this.accessPermit = str7;
            this.countryIso = str8;
            this.isSuspend = z;
            this.isMemorial = z2;
            this.isDeactivated = z3;
            this.involvedChatIds = hashSet;
            this.isVerifiedCreator = z4;
            this.friendNickname = str9;
            this.phoneNumber = str10;
            this.phoneticName = str11;
            this.createdAt = j3;
            this.newBadgeUpdatedAt = j4;
            this.newBadgeSeenAt = j5;
            this.screenToken = j6;
            this.isFavorite = z5;
            this.isHidden = z6;
            this.isBrandNew = z7;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Friend o(Friend friend, long j, String str, String str2, String str3, String str4, String str5, String str6, long j2, String str7, String str8, boolean z, boolean z2, boolean z3, HashSet hashSet, boolean z4, String str9, String str10, String str11, long j3, long j4, long j5, long j6, boolean z5, boolean z6, boolean z7, int i, Object obj) {
            boolean z8;
            boolean z9;
            long j7 = (i & 1) != 0 ? friend.id : j;
            String str12 = (i & 2) != 0 ? friend.nickname : str;
            String str13 = (i & 4) != 0 ? friend.contactName : str2;
            String str14 = (i & 8) != 0 ? friend.profileImageUrl : str3;
            String str15 = (i & 16) != 0 ? friend.fullProfileImageUrl : str4;
            String str16 = (i & 32) != 0 ? friend.originalProfileImageUrl : str5;
            String str17 = (i & 64) != 0 ? friend.statusMessage : str6;
            long j8 = (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? friend.accountId : j2;
            String str18 = (i & 256) != 0 ? friend.accessPermit : str7;
            String str19 = (i & 512) != 0 ? friend.countryIso : str8;
            boolean z10 = (i & 1024) != 0 ? friend.isSuspend : z;
            boolean z11 = (i & 2048) != 0 ? friend.isMemorial : z2;
            long j9 = j7;
            boolean z12 = (i & 4096) != 0 ? friend.isDeactivated : z3;
            HashSet hashSet2 = (i & 8192) != 0 ? friend.involvedChatIds : hashSet;
            boolean z13 = z12;
            boolean z14 = (i & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? friend.isVerifiedCreator : z4;
            String str20 = (i & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? friend.friendNickname : str9;
            String str21 = (i & 65536) != 0 ? friend.phoneNumber : str10;
            String str22 = (i & 131072) != 0 ? friend.phoneticName : str11;
            boolean z15 = z14;
            long j10 = (i & 262144) != 0 ? friend.createdAt : j3;
            long j11 = (i & 524288) != 0 ? friend.newBadgeUpdatedAt : j4;
            long j12 = (i & 1048576) != 0 ? friend.newBadgeSeenAt : j5;
            long j13 = (i & 2097152) != 0 ? friend.screenToken : j6;
            boolean z16 = (i & 4194304) != 0 ? friend.isFavorite : z5;
            boolean z17 = (i & 8388608) != 0 ? friend.isHidden : z6;
            if ((i & 16777216) != 0) {
                z9 = z16;
                z8 = friend.isBrandNew;
            } else {
                z8 = z7;
                z9 = z16;
            }
            return friend.n(j9, str12, str13, str14, str15, str16, str17, j8, str18, str19, z10, z11, z13, hashSet2, z15, str20, str21, str22, j10, j11, j12, j13, z9, z17, z8);
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getAccessPermit() {
            return this.accessPermit;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: b, reason: from getter */
        public long getAccountId() {
            return this.accountId;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getContactName() {
            return this.contactName;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getCountryIso() {
            return this.countryIso;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: e, reason: from getter */
        public String getFullProfileImageUrl() {
            return this.fullProfileImageUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Friend)) {
                return false;
            }
            Friend friend = (Friend) other;
            return this.id == friend.id && Intrinsics.e(this.nickname, friend.nickname) && Intrinsics.e(this.contactName, friend.contactName) && Intrinsics.e(this.profileImageUrl, friend.profileImageUrl) && Intrinsics.e(this.fullProfileImageUrl, friend.fullProfileImageUrl) && Intrinsics.e(this.originalProfileImageUrl, friend.originalProfileImageUrl) && Intrinsics.e(this.statusMessage, friend.statusMessage) && this.accountId == friend.accountId && Intrinsics.e(this.accessPermit, friend.accessPermit) && Intrinsics.e(this.countryIso, friend.countryIso) && this.isSuspend == friend.isSuspend && this.isMemorial == friend.isMemorial && this.isDeactivated == friend.isDeactivated && Intrinsics.e(this.involvedChatIds, friend.involvedChatIds) && this.isVerifiedCreator == friend.isVerifiedCreator && Intrinsics.e(this.friendNickname, friend.friendNickname) && Intrinsics.e(this.phoneNumber, friend.phoneNumber) && Intrinsics.e(this.phoneticName, friend.phoneticName) && this.createdAt == friend.createdAt && this.newBadgeUpdatedAt == friend.newBadgeUpdatedAt && this.newBadgeSeenAt == friend.newBadgeSeenAt && this.screenToken == friend.screenToken && this.isFavorite == friend.isFavorite && this.isHidden == friend.isHidden && this.isBrandNew == friend.isBrandNew;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: f, reason: from getter */
        public long getId() {
            return this.id;
        }

        @Override // Qr.m
        public HashSet<Long> g() {
            return this.involvedChatIds;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: h, reason: from getter */
        public String getNickname() {
            return this.nickname;
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.id) * 31) + this.nickname.hashCode()) * 31;
            String str = this.contactName;
            int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.profileImageUrl.hashCode()) * 31) + this.fullProfileImageUrl.hashCode()) * 31) + this.originalProfileImageUrl.hashCode()) * 31) + this.statusMessage.hashCode()) * 31) + Long.hashCode(this.accountId)) * 31;
            String str2 = this.accessPermit;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.countryIso;
            int iHashCode4 = (((((((((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.isSuspend)) * 31) + Boolean.hashCode(this.isMemorial)) * 31) + Boolean.hashCode(this.isDeactivated)) * 31) + this.involvedChatIds.hashCode()) * 31) + Boolean.hashCode(this.isVerifiedCreator)) * 31) + this.friendNickname.hashCode()) * 31) + this.phoneNumber.hashCode()) * 31;
            String str4 = this.phoneticName;
            return ((((((((((((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.newBadgeUpdatedAt)) * 31) + Long.hashCode(this.newBadgeSeenAt)) * 31) + Long.hashCode(this.screenToken)) * 31) + Boolean.hashCode(this.isFavorite)) * 31) + Boolean.hashCode(this.isHidden)) * 31) + Boolean.hashCode(this.isBrandNew);
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: i, reason: from getter */
        public String getOriginalProfileImageUrl() {
            return this.originalProfileImageUrl;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: j, reason: from getter */
        public String getProfileImageUrl() {
            return this.profileImageUrl;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: k, reason: from getter */
        public boolean getIsDeactivated() {
            return this.isDeactivated;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: l, reason: from getter */
        public boolean getIsMemorial() {
            return this.isMemorial;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: m, reason: from getter */
        public boolean getIsSuspend() {
            return this.isSuspend;
        }

        public final Friend n(long id, String nickname, String contactName, String profileImageUrl, String fullProfileImageUrl, String originalProfileImageUrl, String statusMessage, long accountId, String accessPermit, String countryIso, boolean isSuspend, boolean isMemorial, boolean isDeactivated, HashSet<Long> involvedChatIds, boolean isVerifiedCreator, String friendNickname, String phoneNumber, String phoneticName, long createdAt, long newBadgeUpdatedAt, long newBadgeSeenAt, long screenToken, boolean isFavorite, boolean isHidden, boolean isBrandNew) {
            Intrinsics.j(nickname, "nickname");
            Intrinsics.j(profileImageUrl, "profileImageUrl");
            Intrinsics.j(fullProfileImageUrl, "fullProfileImageUrl");
            Intrinsics.j(originalProfileImageUrl, "originalProfileImageUrl");
            Intrinsics.j(statusMessage, "statusMessage");
            Intrinsics.j(involvedChatIds, "involvedChatIds");
            Intrinsics.j(friendNickname, "friendNickname");
            Intrinsics.j(phoneNumber, "phoneNumber");
            return new Friend(id, nickname, contactName, profileImageUrl, fullProfileImageUrl, originalProfileImageUrl, statusMessage, accountId, accessPermit, countryIso, isSuspend, isMemorial, isDeactivated, involvedChatIds, isVerifiedCreator, friendNickname, phoneNumber, phoneticName, createdAt, newBadgeUpdatedAt, newBadgeSeenAt, screenToken, isFavorite, isHidden, isBrandNew);
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final String getFriendNickname() {
            return this.friendNickname;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final long getNewBadgeSeenAt() {
            return this.newBadgeSeenAt;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final long getNewBadgeUpdatedAt() {
            return this.newBadgeUpdatedAt;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final String getPhoneticName() {
            return this.phoneticName;
        }

        public String toString() {
            return "Friend(id=" + this.id + ", nickname=" + this.nickname + ", contactName=" + this.contactName + ", profileImageUrl=" + this.profileImageUrl + ", fullProfileImageUrl=" + this.fullProfileImageUrl + ", originalProfileImageUrl=" + this.originalProfileImageUrl + ", statusMessage=" + this.statusMessage + ", accountId=" + this.accountId + ", accessPermit=" + this.accessPermit + ", countryIso=" + this.countryIso + ", isSuspend=" + this.isSuspend + ", isMemorial=" + this.isMemorial + ", isDeactivated=" + this.isDeactivated + ", involvedChatIds=" + this.involvedChatIds + ", isVerifiedCreator=" + this.isVerifiedCreator + ", friendNickname=" + this.friendNickname + ", phoneNumber=" + this.phoneNumber + ", phoneticName=" + this.phoneticName + ", createdAt=" + this.createdAt + ", newBadgeUpdatedAt=" + this.newBadgeUpdatedAt + ", newBadgeSeenAt=" + this.newBadgeSeenAt + ", screenToken=" + this.screenToken + ", isFavorite=" + this.isFavorite + ", isHidden=" + this.isHidden + ", isBrandNew=" + this.isBrandNew + ")";
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final long getScreenToken() {
            return this.screenToken;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public String getStatusMessage() {
            return this.statusMessage;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final boolean getIsBrandNew() {
            return this.isBrandNew;
        }

        /* JADX INFO: renamed from: x, reason: from getter */
        public final boolean getIsFavorite() {
            return this.isFavorite;
        }

        /* JADX INFO: renamed from: y, reason: from getter */
        public final boolean getIsHidden() {
            return this.isHidden;
        }

        /* JADX INFO: renamed from: z, reason: from getter */
        public boolean getIsVerifiedCreator() {
            return this.isVerifiedCreator;
        }
    }

    /* JADX INFO: renamed from: Qr.m$b, reason: from toString */
    /* JADX INFO: compiled from: User.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0012j\b\u0012\u0004\u0012\u00020\u0002`\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\u0006\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b'\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010(\u001a\u0004\b+\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010\u001bR\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b/\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b#\u0010&R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b0\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b*\u0010\u001bR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0010\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\b2\u00105R\u001a\u0010\u0011\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b1\u00105R*\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0012j\b\u0012\u0004\u0012\u00020\u0002`\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b-\u00109R\u001a\u0010\u0015\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u00103\u001a\u0004\b:\u00105R\u0017\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b;\u00103\u001a\u0004\b7\u00105R\u0017\u0010\u0017\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b<\u00103\u001a\u0004\b6\u00105¨\u0006="}, d2 = {"LQr/m$b;", "LQr/m;", "", "id", "", "nickname", "contactName", "profileImageUrl", "fullProfileImageUrl", "originalProfileImageUrl", "statusMessage", "accountId", "accessPermit", "countryIso", "", "isSuspend", "isMemorial", "isDeactivated", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "involvedChatIds", "isVerifiedCreator", "isSuspectedImposter", "isPurged", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZZZLjava/util/HashSet;ZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "J", "f", "()J", "c", "Ljava/lang/String;", "h", "d", "e", "j", "g", "i", "getStatusMessage", "a", "k", "l", "Z", "m", "()Z", "n", "o", "Ljava/util/HashSet;", "()Ljava/util/HashSet;", "p", "q", "r", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NonFriend extends m {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String nickname;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String contactName;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String profileImageUrl;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final String fullProfileImageUrl;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final String originalProfileImageUrl;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final String statusMessage;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long accountId;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final String accessPermit;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final String countryIso;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final boolean isSuspend;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final boolean isMemorial;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final boolean isDeactivated;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final HashSet<Long> involvedChatIds;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final boolean isVerifiedCreator;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        public final boolean isSuspectedImposter;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        public final boolean isPurged;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NonFriend(long j, String str, String str2, String str3, String str4, String str5, String str6, long j2, String str7, String str8, boolean z, boolean z2, boolean z3, HashSet<Long> hashSet, boolean z4, boolean z5, boolean z6) {
            super(null);
            Intrinsics.j(str, "nickname");
            Intrinsics.j(str3, "profileImageUrl");
            Intrinsics.j(str4, "fullProfileImageUrl");
            Intrinsics.j(str5, "originalProfileImageUrl");
            Intrinsics.j(str6, "statusMessage");
            Intrinsics.j(hashSet, "involvedChatIds");
            this.id = j;
            this.nickname = str;
            this.contactName = str2;
            this.profileImageUrl = str3;
            this.fullProfileImageUrl = str4;
            this.originalProfileImageUrl = str5;
            this.statusMessage = str6;
            this.accountId = j2;
            this.accessPermit = str7;
            this.countryIso = str8;
            this.isSuspend = z;
            this.isMemorial = z2;
            this.isDeactivated = z3;
            this.involvedChatIds = hashSet;
            this.isVerifiedCreator = z4;
            this.isSuspectedImposter = z5;
            this.isPurged = z6;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getAccessPermit() {
            return this.accessPermit;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: b, reason: from getter */
        public long getAccountId() {
            return this.accountId;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getContactName() {
            return this.contactName;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getCountryIso() {
            return this.countryIso;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: e, reason: from getter */
        public String getFullProfileImageUrl() {
            return this.fullProfileImageUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NonFriend)) {
                return false;
            }
            NonFriend nonFriend = (NonFriend) other;
            return this.id == nonFriend.id && Intrinsics.e(this.nickname, nonFriend.nickname) && Intrinsics.e(this.contactName, nonFriend.contactName) && Intrinsics.e(this.profileImageUrl, nonFriend.profileImageUrl) && Intrinsics.e(this.fullProfileImageUrl, nonFriend.fullProfileImageUrl) && Intrinsics.e(this.originalProfileImageUrl, nonFriend.originalProfileImageUrl) && Intrinsics.e(this.statusMessage, nonFriend.statusMessage) && this.accountId == nonFriend.accountId && Intrinsics.e(this.accessPermit, nonFriend.accessPermit) && Intrinsics.e(this.countryIso, nonFriend.countryIso) && this.isSuspend == nonFriend.isSuspend && this.isMemorial == nonFriend.isMemorial && this.isDeactivated == nonFriend.isDeactivated && Intrinsics.e(this.involvedChatIds, nonFriend.involvedChatIds) && this.isVerifiedCreator == nonFriend.isVerifiedCreator && this.isSuspectedImposter == nonFriend.isSuspectedImposter && this.isPurged == nonFriend.isPurged;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: f, reason: from getter */
        public long getId() {
            return this.id;
        }

        @Override // Qr.m
        public HashSet<Long> g() {
            return this.involvedChatIds;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: h, reason: from getter */
        public String getNickname() {
            return this.nickname;
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.id) * 31) + this.nickname.hashCode()) * 31;
            String str = this.contactName;
            int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.profileImageUrl.hashCode()) * 31) + this.fullProfileImageUrl.hashCode()) * 31) + this.originalProfileImageUrl.hashCode()) * 31) + this.statusMessage.hashCode()) * 31) + Long.hashCode(this.accountId)) * 31;
            String str2 = this.accessPermit;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.countryIso;
            return ((((((((((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSuspend)) * 31) + Boolean.hashCode(this.isMemorial)) * 31) + Boolean.hashCode(this.isDeactivated)) * 31) + this.involvedChatIds.hashCode()) * 31) + Boolean.hashCode(this.isVerifiedCreator)) * 31) + Boolean.hashCode(this.isSuspectedImposter)) * 31) + Boolean.hashCode(this.isPurged);
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: i, reason: from getter */
        public String getOriginalProfileImageUrl() {
            return this.originalProfileImageUrl;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: j, reason: from getter */
        public String getProfileImageUrl() {
            return this.profileImageUrl;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: k, reason: from getter */
        public boolean getIsDeactivated() {
            return this.isDeactivated;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: l, reason: from getter */
        public boolean getIsMemorial() {
            return this.isMemorial;
        }

        @Override // Qr.m
        /* JADX INFO: renamed from: m, reason: from getter */
        public boolean getIsSuspend() {
            return this.isSuspend;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getIsPurged() {
            return this.isPurged;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final boolean getIsSuspectedImposter() {
            return this.isSuspectedImposter;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public boolean getIsVerifiedCreator() {
            return this.isVerifiedCreator;
        }

        public String toString() {
            return "NonFriend(id=" + this.id + ", nickname=" + this.nickname + ", contactName=" + this.contactName + ", profileImageUrl=" + this.profileImageUrl + ", fullProfileImageUrl=" + this.fullProfileImageUrl + ", originalProfileImageUrl=" + this.originalProfileImageUrl + ", statusMessage=" + this.statusMessage + ", accountId=" + this.accountId + ", accessPermit=" + this.accessPermit + ", countryIso=" + this.countryIso + ", isSuspend=" + this.isSuspend + ", isMemorial=" + this.isMemorial + ", isDeactivated=" + this.isDeactivated + ", involvedChatIds=" + this.involvedChatIds + ", isVerifiedCreator=" + this.isVerifiedCreator + ", isSuspectedImposter=" + this.isSuspectedImposter + ", isPurged=" + this.isPurged + ")";
        }
    }

    public /* synthetic */ m(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract String getAccessPermit();

    /* JADX INFO: renamed from: b */
    public abstract long getAccountId();

    /* JADX INFO: renamed from: c */
    public abstract String getContactName();

    /* JADX INFO: renamed from: d */
    public abstract String getCountryIso();

    /* JADX INFO: renamed from: e */
    public abstract String getFullProfileImageUrl();

    /* JADX INFO: renamed from: f */
    public abstract long getId();

    public abstract HashSet<Long> g();

    /* JADX INFO: renamed from: h */
    public abstract String getNickname();

    /* JADX INFO: renamed from: i */
    public abstract String getOriginalProfileImageUrl();

    /* JADX INFO: renamed from: j */
    public abstract String getProfileImageUrl();

    /* JADX INFO: renamed from: k */
    public abstract boolean getIsDeactivated();

    /* JADX INFO: renamed from: l */
    public abstract boolean getIsMemorial();

    /* JADX INFO: renamed from: m */
    public abstract boolean getIsSuspend();

    public m() {
    }
}
