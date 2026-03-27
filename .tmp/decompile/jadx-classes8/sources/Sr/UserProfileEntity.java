package Sr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Sr.e, reason: from toString */
/* JADX INFO: compiled from: UserProfileEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0013B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u001b"}, d2 = {"LSr/e;", "", "", "id", "", "profileId", "profileAction", "birthdayBottomSheetLastSeen", "<init>", "(JLjava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "Ljava/lang/String;", "d", "c", "e", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserProfileEntity {
    public static final int f = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String profileId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String profileAction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long birthdayBottomSheetLastSeen;

    public UserProfileEntity(long j, String str, String str2, long j2) {
        this.id = j;
        this.profileId = str;
        this.profileAction = str2;
        this.birthdayBottomSheetLastSeen = j2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBirthdayBottomSheetLastSeen() {
        return this.birthdayBottomSheetLastSeen;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getProfileAction() {
        return this.profileAction;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProfileId() {
        return this.profileId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserProfileEntity)) {
            return false;
        }
        UserProfileEntity userProfileEntity = (UserProfileEntity) other;
        return this.id == userProfileEntity.id && Intrinsics.e(this.profileId, userProfileEntity.profileId) && Intrinsics.e(this.profileAction, userProfileEntity.profileAction) && this.birthdayBottomSheetLastSeen == userProfileEntity.birthdayBottomSheetLastSeen;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        String str = this.profileId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.profileAction;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.birthdayBottomSheetLastSeen);
    }

    public String toString() {
        return "UserProfileEntity(id=" + this.id + ", profileId=" + this.profileId + ", profileAction=" + this.profileAction + ", birthdayBottomSheetLastSeen=" + this.birthdayBottomSheetLastSeen + ")";
    }
}
