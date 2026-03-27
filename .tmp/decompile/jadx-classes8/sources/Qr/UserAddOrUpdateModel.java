package Qr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Qr.o, reason: from toString */
/* JADX INFO: compiled from: UserAddOrUpdateModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"LQr/o;", "", "LQr/o$a;", "user", "LQr/e;", "feedHiddenUserUpdateModel", "<init>", "(LQr/o$a;LQr/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LQr/o$a;", "b", "()LQr/o$a;", "LQr/e;", "()LQr/e;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserAddOrUpdateModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final User user;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final FeedHiddenUserUpdateModel feedHiddenUserUpdateModel;

    /* JADX INFO: renamed from: Qr.o$a, reason: from toString */
    /* JADX INFO: compiled from: UserAddOrUpdateModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0013\u0012\u0006\u0010\u0015\u001a\u00020\b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0017\u001a\u00020\b\u0012\u0006\u0010\u0018\u001a\u00020\b\u0012\u0006\u0010\u0019\u001a\u00020\b\u0012\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010 R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b1\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b5\u00104\u001a\u0004\b6\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010%\u001a\u0004\b8\u0010'R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b-\u00104\u001a\u0004\b7\u0010\u001eR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b,\u0010\u001eR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b6\u00104\u001a\u0004\b3\u0010\u001eR\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u00104\u001a\u0004\b5\u0010\u001eR\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00138\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b$\u0010;R\u0017\u0010\u0015\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b<\u0010.\u001a\u0004\b=\u00100R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b)\u0010\u001eR\u0017\u0010\u0017\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b>\u0010.\u001a\u0004\b9\u00100R\u0017\u0010\u0018\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b?\u0010.\u001a\u0004\b<\u00100R\u0017\u0010\u0019\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b?\u00100R\u0017\u0010\u001a\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b=\u0010.\u001a\u0004\b>\u00100¨\u0006@"}, d2 = {"LQr/o$a;", "", "", "id", "accountId", "", "userType", "relation", "", "isSuspended", "isMemorial", "", "nickName", "statusMessage", "screenToken", "profileImageUrl", "fullProfileImageUrl", "originalProfileImageUrl", "phoneNumber", "LQr/f;", "accessPermit", "isVerifiedCreator", "friendNickName", "isFavorite", "isHidden", "isSuspectedImpostor", "isPurged", "<init>", "(JJIIZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQr/f;ZLjava/lang/String;ZZZZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "e", "()J", "b", "c", "I", "m", "d", "j", "Z", "s", "()Z", "f", "p", "g", "Ljava/lang/String;", "h", "l", "i", "k", "n", "LQr/f;", "()LQr/f;", "o", "t", "q", "r", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class User {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long accountId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final int userType;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final int relation;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean isSuspended;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean isMemorial;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final String nickName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final String statusMessage;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long screenToken;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final String profileImageUrl;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final String fullProfileImageUrl;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final String originalProfileImageUrl;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final String phoneNumber;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final f<String> accessPermit;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final boolean isVerifiedCreator;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final String friendNickName;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        public final boolean isFavorite;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        public final boolean isHidden;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
        public final boolean isSuspectedImpostor;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
        public final boolean isPurged;

        public User(long j, long j2, int i, int i2, boolean z, boolean z2, String str, String str2, long j3, String str3, String str4, String str5, String str6, f<String> fVar, boolean z3, String str7, boolean z4, boolean z5, boolean z6, boolean z7) {
            Intrinsics.j(str, "nickName");
            Intrinsics.j(str6, "phoneNumber");
            Intrinsics.j(fVar, "accessPermit");
            this.id = j;
            this.accountId = j2;
            this.userType = i;
            this.relation = i2;
            this.isSuspended = z;
            this.isMemorial = z2;
            this.nickName = str;
            this.statusMessage = str2;
            this.screenToken = j3;
            this.profileImageUrl = str3;
            this.fullProfileImageUrl = str4;
            this.originalProfileImageUrl = str5;
            this.phoneNumber = str6;
            this.accessPermit = fVar;
            this.isVerifiedCreator = z3;
            this.friendNickName = str7;
            this.isFavorite = z4;
            this.isHidden = z5;
            this.isSuspectedImpostor = z6;
            this.isPurged = z7;
        }

        public final f<String> a() {
            return this.accessPermit;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getAccountId() {
            return this.accountId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getFriendNickName() {
            return this.friendNickName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getFullProfileImageUrl() {
            return this.fullProfileImageUrl;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof User)) {
                return false;
            }
            User user = (User) other;
            return this.id == user.id && this.accountId == user.accountId && this.userType == user.userType && this.relation == user.relation && this.isSuspended == user.isSuspended && this.isMemorial == user.isMemorial && Intrinsics.e(this.nickName, user.nickName) && Intrinsics.e(this.statusMessage, user.statusMessage) && this.screenToken == user.screenToken && Intrinsics.e(this.profileImageUrl, user.profileImageUrl) && Intrinsics.e(this.fullProfileImageUrl, user.fullProfileImageUrl) && Intrinsics.e(this.originalProfileImageUrl, user.originalProfileImageUrl) && Intrinsics.e(this.phoneNumber, user.phoneNumber) && Intrinsics.e(this.accessPermit, user.accessPermit) && this.isVerifiedCreator == user.isVerifiedCreator && Intrinsics.e(this.friendNickName, user.friendNickName) && this.isFavorite == user.isFavorite && this.isHidden == user.isHidden && this.isSuspectedImpostor == user.isSuspectedImpostor && this.isPurged == user.isPurged;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getNickName() {
            return this.nickName;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getOriginalProfileImageUrl() {
            return this.originalProfileImageUrl;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.accountId)) * 31) + Integer.hashCode(this.userType)) * 31) + Integer.hashCode(this.relation)) * 31) + Boolean.hashCode(this.isSuspended)) * 31) + Boolean.hashCode(this.isMemorial)) * 31) + this.nickName.hashCode()) * 31;
            String str = this.statusMessage;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.screenToken)) * 31;
            String str2 = this.profileImageUrl;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.fullProfileImageUrl;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.originalProfileImageUrl;
            int iHashCode5 = (((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.phoneNumber.hashCode()) * 31) + this.accessPermit.hashCode()) * 31) + Boolean.hashCode(this.isVerifiedCreator)) * 31;
            String str5 = this.friendNickName;
            return ((((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.isFavorite)) * 31) + Boolean.hashCode(this.isHidden)) * 31) + Boolean.hashCode(this.isSuspectedImpostor)) * 31) + Boolean.hashCode(this.isPurged);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getProfileImageUrl() {
            return this.profileImageUrl;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getRelation() {
            return this.relation;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final long getScreenToken() {
            return this.screenToken;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getStatusMessage() {
            return this.statusMessage;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final int getUserType() {
            return this.userType;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getIsFavorite() {
            return this.isFavorite;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final boolean getIsHidden() {
            return this.isHidden;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final boolean getIsMemorial() {
            return this.isMemorial;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final boolean getIsPurged() {
            return this.isPurged;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final boolean getIsSuspectedImpostor() {
            return this.isSuspectedImpostor;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final boolean getIsSuspended() {
            return this.isSuspended;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final boolean getIsVerifiedCreator() {
            return this.isVerifiedCreator;
        }

        public String toString() {
            return "User(id=" + this.id + ", accountId=" + this.accountId + ", userType=" + this.userType + ", relation=" + this.relation + ", isSuspended=" + this.isSuspended + ", isMemorial=" + this.isMemorial + ", nickName=" + this.nickName + ", statusMessage=" + this.statusMessage + ", screenToken=" + this.screenToken + ", profileImageUrl=" + this.profileImageUrl + ", fullProfileImageUrl=" + this.fullProfileImageUrl + ", originalProfileImageUrl=" + this.originalProfileImageUrl + ", phoneNumber=" + this.phoneNumber + ", accessPermit=" + this.accessPermit + ", isVerifiedCreator=" + this.isVerifiedCreator + ", friendNickName=" + this.friendNickName + ", isFavorite=" + this.isFavorite + ", isHidden=" + this.isHidden + ", isSuspectedImpostor=" + this.isSuspectedImpostor + ", isPurged=" + this.isPurged + ")";
        }
    }

    public UserAddOrUpdateModel(User user, FeedHiddenUserUpdateModel feedHiddenUserUpdateModel) {
        Intrinsics.j(user, "user");
        Intrinsics.j(feedHiddenUserUpdateModel, "feedHiddenUserUpdateModel");
        this.user = user;
        this.feedHiddenUserUpdateModel = feedHiddenUserUpdateModel;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FeedHiddenUserUpdateModel getFeedHiddenUserUpdateModel() {
        return this.feedHiddenUserUpdateModel;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final User getUser() {
        return this.user;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAddOrUpdateModel)) {
            return false;
        }
        UserAddOrUpdateModel userAddOrUpdateModel = (UserAddOrUpdateModel) other;
        return Intrinsics.e(this.user, userAddOrUpdateModel.user) && Intrinsics.e(this.feedHiddenUserUpdateModel, userAddOrUpdateModel.feedHiddenUserUpdateModel);
    }

    public int hashCode() {
        return (this.user.hashCode() * 31) + this.feedHiddenUserUpdateModel.hashCode();
    }

    public String toString() {
        return "UserAddOrUpdateModel(user=" + this.user + ", feedHiddenUserUpdateModel=" + this.feedHiddenUserUpdateModel + ")";
    }
}
