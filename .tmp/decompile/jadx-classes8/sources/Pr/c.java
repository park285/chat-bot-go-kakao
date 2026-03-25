package Pr;

import Qr.ProfileIdUpdateModel;
import Sr.UserProfile;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: SyncEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"LPr/c;", "LPr/a;", "b", "c", "d", "f", "e", "a", "LPr/c$a;", "LPr/c$b;", "LPr/c$c;", "LPr/c$d;", "LPr/c$e;", "LPr/c$f;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c extends a {

    /* JADX INFO: renamed from: Pr.c$a, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LPr/c$a;", "LPr/c;", "", "profileId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ClearDesignatedProfileId implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String profileId;

        public ClearDesignatedProfileId(String str) {
            Intrinsics.j(str, "profileId");
            this.profileId = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getProfileId() {
            return this.profileId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ClearDesignatedProfileId) && Intrinsics.e(this.profileId, ((ClearDesignatedProfileId) other).profileId);
        }

        public int hashCode() {
            return this.profileId.hashCode();
        }

        public String toString() {
            return "ClearDesignatedProfileId(profileId=" + this.profileId + ")";
        }
    }

    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LPr/c$b;", "LPr/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class b implements c {
        public static final b a = new b();

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -1343932323;
        }

        public String toString() {
            return "RemoveAllUserProfiles";
        }
    }

    /* JADX INFO: renamed from: Pr.c$c, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/c$c;", "LPr/c;", "", "", "ids", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RemoveUserProfiles implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        public RemoveUserProfiles(List<Long> list) {
            Intrinsics.j(list, "ids");
            this.ids = list;
        }

        public final List<Long> a() {
            return this.ids;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RemoveUserProfiles) && Intrinsics.e(this.ids, ((RemoveUserProfiles) other).ids);
        }

        public int hashCode() {
            return this.ids.hashCode();
        }

        public String toString() {
            return "RemoveUserProfiles(ids=" + this.ids + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.c$d, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"LPr/c$d;", "LPr/c;", "", "id", "Lorg/json/JSONObject;", "action", "<init>", "(JLorg/json/JSONObject;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateProfileAction implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final JSONObject action;

        public UpdateProfileAction(long j, JSONObject jSONObject) {
            Intrinsics.j(jSONObject, "action");
            this.id = j;
            this.action = jSONObject;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final JSONObject getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateProfileAction)) {
                return false;
            }
            UpdateProfileAction updateProfileAction = (UpdateProfileAction) other;
            return this.id == updateProfileAction.id && Intrinsics.e(this.action, updateProfileAction.action);
        }

        public int hashCode() {
            return (Long.hashCode(this.id) * 31) + this.action.hashCode();
        }

        public String toString() {
            return "UpdateProfileAction(id=" + this.id + ", action=" + this.action + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.c$e, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/c$e;", "LPr/c;", "", "LQr/k;", "models", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateProfileId implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<ProfileIdUpdateModel> models;

        public UpdateProfileId(List<ProfileIdUpdateModel> list) {
            Intrinsics.j(list, "models");
            this.models = list;
        }

        public final List<ProfileIdUpdateModel> a() {
            return this.models;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateProfileId) && Intrinsics.e(this.models, ((UpdateProfileId) other).models);
        }

        public int hashCode() {
            return this.models.hashCode();
        }

        public String toString() {
            return "UpdateProfileId(models=" + this.models + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.c$f, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LPr/c$f;", "LPr/c;", "LSr/a;", "userProfile", "<init>", "(LSr/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LSr/a;", "()LSr/a;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateUserProfile implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final UserProfile userProfile;

        public UpdateUserProfile(UserProfile userProfile) {
            Intrinsics.j(userProfile, "userProfile");
            this.userProfile = userProfile;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final UserProfile getUserProfile() {
            return this.userProfile;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateUserProfile) && Intrinsics.e(this.userProfile, ((UpdateUserProfile) other).userProfile);
        }

        public int hashCode() {
            return this.userProfile.hashCode();
        }

        public String toString() {
            return "UpdateUserProfile(userProfile=" + this.userProfile + ")";
        }
    }
}
