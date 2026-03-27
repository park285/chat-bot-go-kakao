package Pr;

import Qr.PartialUpdateNewBadgeUpdateAtModel;
import Qr.PartialUpdateUserModel;
import Qr.ProfileFetchedUserUpdateModel;
import Qr.ProfileSeenUserUpdateModel;
import Qr.UserAddModelFromExpertProfile;
import Qr.UserAddOrUpdateModel;
import Qr.UserAddOrUpdateModelFromChatData;
import Qr.UserAddOrUpdateModelFromChatInfo;
import Qr.UserAddOrUpdateModelFromMember;
import Qr.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:$\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%\u0082\u0001$&'()*+,-./0123456789:;<=>?@ABCDEFGHI¨\u0006J"}, d2 = {"LPr/d;", "LPr/a;", "g", "I", "J", "a", "b", "c", "d", "e", "f", "n", "k", "j", "l", "m", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "F", "y", "z", "A", "B", "D", "E", "G", "C", "H", "i", "h", "LPr/d$a;", "LPr/d$b;", "LPr/d$c;", "LPr/d$d;", "LPr/d$e;", "LPr/d$f;", "LPr/d$g;", "LPr/d$h;", "LPr/d$i;", "LPr/d$j;", "LPr/d$k;", "LPr/d$l;", "LPr/d$m;", "LPr/d$n;", "LPr/d$o;", "LPr/d$p;", "LPr/d$q;", "LPr/d$r;", "LPr/d$s;", "LPr/d$t;", "LPr/d$u;", "LPr/d$v;", "LPr/d$w;", "LPr/d$x;", "LPr/d$y;", "LPr/d$z;", "LPr/d$A;", "LPr/d$B;", "LPr/d$C;", "LPr/d$D;", "LPr/d$E;", "LPr/d$F;", "LPr/d$G;", "LPr/d$H;", "LPr/d$I;", "LPr/d$J;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d extends a {

    /* JADX INFO: renamed from: Pr.d$A, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\t¨\u0006\u0017"}, d2 = {"LPr/d$A;", "LPr/d;", "", "id", "", "phoneNumber", "<init>", "(JLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Ljava/lang/String;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdatePhoneNumber implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String phoneNumber;

        public UpdatePhoneNumber(long j, String str) {
            this.id = j;
            this.phoneNumber = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatePhoneNumber)) {
                return false;
            }
            UpdatePhoneNumber updatePhoneNumber = (UpdatePhoneNumber) other;
            return this.id == updatePhoneNumber.id && Intrinsics.e(this.phoneNumber, updatePhoneNumber.phoneNumber);
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.id) * 31;
            String str = this.phoneNumber;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "UpdatePhoneNumber(id=" + this.id + ", phoneNumber=" + this.phoneNumber + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$B, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$B;", "LPr/d;", "", "", "ids", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdatePurged implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        public UpdatePurged(List<Long> list) {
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
            return (other instanceof UpdatePurged) && Intrinsics.e(this.ids, ((UpdatePurged) other).ids);
        }

        public int hashCode() {
            return this.ids.hashCode();
        }

        public String toString() {
            return "UpdatePurged(ids=" + this.ids + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$C, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001b\u0010\u0018\u001a\u00060\u0013j\u0002`\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, d2 = {"LPr/d$C;", "LPr/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "", "a", "Ljava/util/List;", "()Ljava/util/List;", "ids", "LQr/w;", "Lcom/kakao/talk/core/user/domain/local/model/Relation;", "b", "LQr/w;", "()LQr/w;", "relation", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateRelations implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final w relation;

        public final List<Long> a() {
            return this.ids;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final w getRelation() {
            return this.relation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateRelations)) {
                return false;
            }
            UpdateRelations updateRelations = (UpdateRelations) other;
            return Intrinsics.e(this.ids, updateRelations.ids) && this.relation == updateRelations.relation;
        }

        public int hashCode() {
            return (this.ids.hashCode() * 31) + this.relation.hashCode();
        }

        public String toString() {
            return "UpdateRelations(ids=" + this.ids + ", relation=" + this.relation + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$D, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"LPr/d$D;", "LPr/d;", "", "id", "screenToken", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateScreenToken implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long screenToken;

        public UpdateScreenToken(long j, long j2) {
            this.id = j;
            this.screenToken = j2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getScreenToken() {
            return this.screenToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateScreenToken)) {
                return false;
            }
            UpdateScreenToken updateScreenToken = (UpdateScreenToken) other;
            return this.id == updateScreenToken.id && this.screenToken == updateScreenToken.screenToken;
        }

        public int hashCode() {
            return (Long.hashCode(this.id) * 31) + Long.hashCode(this.screenToken);
        }

        public String toString() {
            return "UpdateScreenToken(id=" + this.id + ", screenToken=" + this.screenToken + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$E, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"LPr/d$E;", "LPr/d;", "", "id", "", "isSuspectedImposter", "<init>", "(JZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Z", "()Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateSuspectedImposter implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isSuspectedImposter;

        public UpdateSuspectedImposter(long j, boolean z) {
            this.id = j;
            this.isSuspectedImposter = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsSuspectedImposter() {
            return this.isSuspectedImposter;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateSuspectedImposter)) {
                return false;
            }
            UpdateSuspectedImposter updateSuspectedImposter = (UpdateSuspectedImposter) other;
            return this.id == updateSuspectedImposter.id && this.isSuspectedImposter == updateSuspectedImposter.isSuspectedImposter;
        }

        public int hashCode() {
            return (Long.hashCode(this.id) * 31) + Boolean.hashCode(this.isSuspectedImposter);
        }

        public String toString() {
            return "UpdateSuspectedImposter(id=" + this.id + ", isSuspectedImposter=" + this.isSuspectedImposter + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$F, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, d2 = {"LPr/d$F;", "LPr/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "a", "J", "()J", "id", "b", "Z", "()Z", "isSuspended", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateSuspended implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isSuspended;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsSuspended() {
            return this.isSuspended;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateSuspended)) {
                return false;
            }
            UpdateSuspended updateSuspended = (UpdateSuspended) other;
            return this.id == updateSuspended.id && this.isSuspended == updateSuspended.isSuspended;
        }

        public int hashCode() {
            return (Long.hashCode(this.id) * 31) + Boolean.hashCode(this.isSuspended);
        }

        public String toString() {
            return "UpdateSuspended(id=" + this.id + ", isSuspended=" + this.isSuspended + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$G, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$G;", "LPr/d;", "", "", "ids", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateUnblock implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        public UpdateUnblock(List<Long> list) {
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
            return (other instanceof UpdateUnblock) && Intrinsics.e(this.ids, ((UpdateUnblock) other).ids);
        }

        public int hashCode() {
            return this.ids.hashCode();
        }

        public String toString() {
            return "UpdateUnblock(ids=" + this.ids + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$H, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$H;", "LPr/d;", "", "", "ids", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateUnknown implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        public UpdateUnknown(List<Long> list) {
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
            return (other instanceof UpdateUnknown) && Intrinsics.e(this.ids, ((UpdateUnknown) other).ids);
        }

        public int hashCode() {
            return this.ids.hashCode();
        }

        public String toString() {
            return "UpdateUnknown(ids=" + this.ids + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$I, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LPr/d$I;", "LPr/d;", "LQr/j;", "model", "<init>", "(LQr/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LQr/j;", "()LQr/j;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateUserByProfileFetch implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final ProfileFetchedUserUpdateModel model;

        public UpdateUserByProfileFetch(ProfileFetchedUserUpdateModel profileFetchedUserUpdateModel) {
            Intrinsics.j(profileFetchedUserUpdateModel, "model");
            this.model = profileFetchedUserUpdateModel;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ProfileFetchedUserUpdateModel getModel() {
            return this.model;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateUserByProfileFetch) && Intrinsics.e(this.model, ((UpdateUserByProfileFetch) other).model);
        }

        public int hashCode() {
            return this.model.hashCode();
        }

        public String toString() {
            return "UpdateUserByProfileFetch(model=" + this.model + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$J, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LPr/d$J;", "LPr/d;", "LQr/l;", "model", "<init>", "(LQr/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LQr/l;", "()LQr/l;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateUserByProfileSeen implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final ProfileSeenUserUpdateModel model;

        public UpdateUserByProfileSeen(ProfileSeenUserUpdateModel profileSeenUserUpdateModel) {
            Intrinsics.j(profileSeenUserUpdateModel, "model");
            this.model = profileSeenUserUpdateModel;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ProfileSeenUserUpdateModel getModel() {
            return this.model;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateUserByProfileSeen) && Intrinsics.e(this.model, ((UpdateUserByProfileSeen) other).model);
        }

        public int hashCode() {
            return this.model.hashCode();
        }

        public String toString() {
            return "UpdateUserByProfileSeen(model=" + this.model + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$a, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LPr/d$a;", "LPr/d;", "LQr/n;", "model", "<init>", "(LQr/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LQr/n;", "()LQr/n;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AddExpertUser implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final UserAddModelFromExpertProfile model;

        public AddExpertUser(UserAddModelFromExpertProfile userAddModelFromExpertProfile) {
            Intrinsics.j(userAddModelFromExpertProfile, "model");
            this.model = userAddModelFromExpertProfile;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final UserAddModelFromExpertProfile getModel() {
            return this.model;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddExpertUser) && Intrinsics.e(this.model, ((AddExpertUser) other).model);
        }

        public int hashCode() {
            return this.model.hashCode();
        }

        public String toString() {
            return "AddExpertUser(model=" + this.model + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$b, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LPr/d$b;", "LPr/d;", "", "id", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AddFriend implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        public AddFriend(long j) {
            this.id = j;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddFriend) && this.id == ((AddFriend) other).id;
        }

        public int hashCode() {
            return Long.hashCode(this.id);
        }

        public String toString() {
            return "AddFriend(id=" + this.id + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$c, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$c;", "LPr/d;", "", "LQr/o$a;", "models", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AddOrUpdateUsers implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<UserAddOrUpdateModel.User> models;

        public AddOrUpdateUsers(List<UserAddOrUpdateModel.User> list) {
            Intrinsics.j(list, "models");
            this.models = list;
        }

        public final List<UserAddOrUpdateModel.User> a() {
            return this.models;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddOrUpdateUsers) && Intrinsics.e(this.models, ((AddOrUpdateUsers) other).models);
        }

        public int hashCode() {
            return this.models.hashCode();
        }

        public String toString() {
            return "AddOrUpdateUsers(models=" + this.models + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$d, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$d;", "LPr/d;", "", "LQr/p;", "models", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AddOrUpdateUsersFromChatData implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<UserAddOrUpdateModelFromChatData> models;

        public AddOrUpdateUsersFromChatData(List<UserAddOrUpdateModelFromChatData> list) {
            Intrinsics.j(list, "models");
            this.models = list;
        }

        public final List<UserAddOrUpdateModelFromChatData> a() {
            return this.models;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddOrUpdateUsersFromChatData) && Intrinsics.e(this.models, ((AddOrUpdateUsersFromChatData) other).models);
        }

        public int hashCode() {
            return this.models.hashCode();
        }

        public String toString() {
            return "AddOrUpdateUsersFromChatData(models=" + this.models + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$e, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$e;", "LPr/d;", "", "LQr/q;", "models", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AddOrUpdateUsersFromChatInfo implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<UserAddOrUpdateModelFromChatInfo> models;

        public AddOrUpdateUsersFromChatInfo(List<UserAddOrUpdateModelFromChatInfo> list) {
            Intrinsics.j(list, "models");
            this.models = list;
        }

        public final List<UserAddOrUpdateModelFromChatInfo> a() {
            return this.models;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddOrUpdateUsersFromChatInfo) && Intrinsics.e(this.models, ((AddOrUpdateUsersFromChatInfo) other).models);
        }

        public int hashCode() {
            return this.models.hashCode();
        }

        public String toString() {
            return "AddOrUpdateUsersFromChatInfo(models=" + this.models + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$f, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$f;", "LPr/d;", "", "LQr/r;", "models", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AddOrUpdateUsersFromMember implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<UserAddOrUpdateModelFromMember> models;

        public AddOrUpdateUsersFromMember(List<UserAddOrUpdateModelFromMember> list) {
            Intrinsics.j(list, "models");
            this.models = list;
        }

        public final List<UserAddOrUpdateModelFromMember> a() {
            return this.models;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddOrUpdateUsersFromMember) && Intrinsics.e(this.models, ((AddOrUpdateUsersFromMember) other).models);
        }

        public int hashCode() {
            return this.models.hashCode();
        }

        public String toString() {
            return "AddOrUpdateUsersFromMember(models=" + this.models + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$g, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"LPr/d$g;", "LPr/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "LQr/o$a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "models", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CreateOrUpdateUsers implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<UserAddOrUpdateModel.User> models;

        public final List<UserAddOrUpdateModel.User> a() {
            return this.models;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreateOrUpdateUsers) && Intrinsics.e(this.models, ((CreateOrUpdateUsers) other).models);
        }

        public int hashCode() {
            return this.models.hashCode();
        }

        public String toString() {
            return "CreateOrUpdateUsers(models=" + this.models + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$h, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$h;", "LPr/d;", "", "LQr/h;", "models", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PartialUpdateNewBadgeUpdatedAt implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<PartialUpdateNewBadgeUpdateAtModel> models;

        public PartialUpdateNewBadgeUpdatedAt(List<PartialUpdateNewBadgeUpdateAtModel> list) {
            Intrinsics.j(list, "models");
            this.models = list;
        }

        public final List<PartialUpdateNewBadgeUpdateAtModel> a() {
            return this.models;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PartialUpdateNewBadgeUpdatedAt) && Intrinsics.e(this.models, ((PartialUpdateNewBadgeUpdatedAt) other).models);
        }

        public int hashCode() {
            return this.models.hashCode();
        }

        public String toString() {
            return "PartialUpdateNewBadgeUpdatedAt(models=" + this.models + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$i, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$i;", "LPr/d;", "", "LQr/i;", "models", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PartialUpdateUsers implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<PartialUpdateUserModel> models;

        public PartialUpdateUsers(List<PartialUpdateUserModel> list) {
            Intrinsics.j(list, "models");
            this.models = list;
        }

        public final List<PartialUpdateUserModel> a() {
            return this.models;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PartialUpdateUsers) && Intrinsics.e(this.models, ((PartialUpdateUsers) other).models);
        }

        public int hashCode() {
            return this.models.hashCode();
        }

        public String toString() {
            return "PartialUpdateUsers(models=" + this.models + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LPr/d$j;", "LPr/d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class C0905j implements d {
        public static final C0905j a = new C0905j();

        public boolean equals(Object other) {
            return this == other || (other instanceof C0905j);
        }

        public int hashCode() {
            return 113731603;
        }

        public String toString() {
            return "RemoveAllContactNames";
        }
    }

    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LPr/d$k;", "LPr/d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class k implements d {
        public static final k a = new k();

        public boolean equals(Object other) {
            return this == other || (other instanceof k);
        }

        public int hashCode() {
            return 836813661;
        }

        public String toString() {
            return "RemoveAllUsers";
        }
    }

    /* JADX INFO: renamed from: Pr.d$l, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$l;", "LPr/d;", "", "", "ids", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RemoveContactNamesByIds implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        public RemoveContactNamesByIds(List<Long> list) {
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
            return (other instanceof RemoveContactNamesByIds) && Intrinsics.e(this.ids, ((RemoveContactNamesByIds) other).ids);
        }

        public int hashCode() {
            return this.ids.hashCode();
        }

        public String toString() {
            return "RemoveContactNamesByIds(ids=" + this.ids + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$m, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u0014"}, d2 = {"LPr/d$m;", "LPr/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "a", "J", "b", "()J", "id", "chatId", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RemoveInvolvedChatIds implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long chatId;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getChatId() {
            return this.chatId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RemoveInvolvedChatIds)) {
                return false;
            }
            RemoveInvolvedChatIds removeInvolvedChatIds = (RemoveInvolvedChatIds) other;
            return this.id == removeInvolvedChatIds.id && this.chatId == removeInvolvedChatIds.chatId;
        }

        public int hashCode() {
            return (Long.hashCode(this.id) * 31) + Long.hashCode(this.chatId);
        }

        public String toString() {
            return "RemoveInvolvedChatIds(id=" + this.id + ", chatId=" + this.chatId + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$n, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$n;", "LPr/d;", "", "", "ids", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RemoveUser implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        public RemoveUser(List<Long> list) {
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
            return (other instanceof RemoveUser) && Intrinsics.e(this.ids, ((RemoveUser) other).ids);
        }

        public int hashCode() {
            return this.ids.hashCode();
        }

        public String toString() {
            return "RemoveUser(ids=" + this.ids + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$o, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$o;", "LPr/d;", "", "", "ids", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetHiddenAndResetFavorite implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        public SetHiddenAndResetFavorite(List<Long> list) {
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
            return (other instanceof SetHiddenAndResetFavorite) && Intrinsics.e(this.ids, ((SetHiddenAndResetFavorite) other).ids);
        }

        public int hashCode() {
            return this.ids.hashCode();
        }

        public String toString() {
            return "SetHiddenAndResetFavorite(ids=" + this.ids + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$p, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LPr/d$p;", "LPr/d;", "", "stamp", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetOffBrandNewBeforeTime implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long stamp;

        public SetOffBrandNewBeforeTime(long j) {
            this.stamp = j;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getStamp() {
            return this.stamp;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetOffBrandNewBeforeTime) && this.stamp == ((SetOffBrandNewBeforeTime) other).stamp;
        }

        public int hashCode() {
            return Long.hashCode(this.stamp);
        }

        public String toString() {
            return "SetOffBrandNewBeforeTime(stamp=" + this.stamp + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$q, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\t¨\u0006\u0017"}, d2 = {"LPr/d$q;", "LPr/d;", "", "id", "", "accessPermit", "<init>", "(JLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "Ljava/lang/String;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateAccessPermit implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessPermit;

        public UpdateAccessPermit(long j, String str) {
            this.id = j;
            this.accessPermit = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAccessPermit() {
            return this.accessPermit;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateAccessPermit)) {
                return false;
            }
            UpdateAccessPermit updateAccessPermit = (UpdateAccessPermit) other;
            return this.id == updateAccessPermit.id && Intrinsics.e(this.accessPermit, updateAccessPermit.accessPermit);
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.id) * 31;
            String str = this.accessPermit;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "UpdateAccessPermit(id=" + this.id + ", accessPermit=" + this.accessPermit + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$r, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LPr/d$r;", "LPr/d;", "", "", "ids", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateBlock implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        public UpdateBlock(List<Long> list) {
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
            return (other instanceof UpdateBlock) && Intrinsics.e(this.ids, ((UpdateBlock) other).ids);
        }

        public int hashCode() {
            return this.ids.hashCode();
        }

        public String toString() {
            return "UpdateBlock(ids=" + this.ids + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$s, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"LPr/d$s;", "LPr/d;", "", "", "ids", "", "isBrandNew", "<init>", "(Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Z", "()Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateBrandNew implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isBrandNew;

        public UpdateBrandNew(List<Long> list, boolean z) {
            Intrinsics.j(list, "ids");
            this.ids = list;
            this.isBrandNew = z;
        }

        public final List<Long> a() {
            return this.ids;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsBrandNew() {
            return this.isBrandNew;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateBrandNew)) {
                return false;
            }
            UpdateBrandNew updateBrandNew = (UpdateBrandNew) other;
            return Intrinsics.e(this.ids, updateBrandNew.ids) && this.isBrandNew == updateBrandNew.isBrandNew;
        }

        public int hashCode() {
            return (this.ids.hashCode() * 31) + Boolean.hashCode(this.isBrandNew);
        }

        public String toString() {
            return "UpdateBrandNew(ids=" + this.ids + ", isBrandNew=" + this.isBrandNew + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$t, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LPr/d$t;", "LPr/d;", "LPr/b;", "model", "<init>", "(LPr/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LPr/b;", "()LPr/b;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateContactNameAndPhoneticName implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final UpdateContactNameAndPhoneticNameModel model;

        public UpdateContactNameAndPhoneticName(UpdateContactNameAndPhoneticNameModel updateContactNameAndPhoneticNameModel) {
            Intrinsics.j(updateContactNameAndPhoneticNameModel, "model");
            this.model = updateContactNameAndPhoneticNameModel;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final UpdateContactNameAndPhoneticNameModel getModel() {
            return this.model;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateContactNameAndPhoneticName) && Intrinsics.e(this.model, ((UpdateContactNameAndPhoneticName) other).model);
        }

        public int hashCode() {
            return this.model.hashCode();
        }

        public String toString() {
            return "UpdateContactNameAndPhoneticName(model=" + this.model + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$u, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"LPr/d$u;", "LPr/d;", "", "", "ids", "createdAt", "<init>", "(Ljava/util/List;J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "J", "()J", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateCreatedAt implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long createdAt;

        public UpdateCreatedAt(List<Long> list, long j) {
            Intrinsics.j(list, "ids");
            this.ids = list;
            this.createdAt = j;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final List<Long> b() {
            return this.ids;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateCreatedAt)) {
                return false;
            }
            UpdateCreatedAt updateCreatedAt = (UpdateCreatedAt) other;
            return Intrinsics.e(this.ids, updateCreatedAt.ids) && this.createdAt == updateCreatedAt.createdAt;
        }

        public int hashCode() {
            return (this.ids.hashCode() * 31) + Long.hashCode(this.createdAt);
        }

        public String toString() {
            return "UpdateCreatedAt(ids=" + this.ids + ", createdAt=" + this.createdAt + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$v, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"LPr/d$v;", "LPr/d;", "", "id", "", "isFavorite", "<init>", "(JZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Z", "()Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateFavorite implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isFavorite;

        public UpdateFavorite(long j, boolean z) {
            this.id = j;
            this.isFavorite = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsFavorite() {
            return this.isFavorite;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateFavorite)) {
                return false;
            }
            UpdateFavorite updateFavorite = (UpdateFavorite) other;
            return this.id == updateFavorite.id && this.isFavorite == updateFavorite.isFavorite;
        }

        public int hashCode() {
            return (Long.hashCode(this.id) * 31) + Boolean.hashCode(this.isFavorite);
        }

        public String toString() {
            return "UpdateFavorite(id=" + this.id + ", isFavorite=" + this.isFavorite + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$w, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\t¨\u0006\u0017"}, d2 = {"LPr/d$w;", "LPr/d;", "", "id", "", "friendNickname", "<init>", "(JLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "Ljava/lang/String;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateFriendNickname implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String friendNickname;

        public UpdateFriendNickname(long j, String str) {
            this.id = j;
            this.friendNickname = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFriendNickname() {
            return this.friendNickname;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateFriendNickname)) {
                return false;
            }
            UpdateFriendNickname updateFriendNickname = (UpdateFriendNickname) other;
            return this.id == updateFriendNickname.id && Intrinsics.e(this.friendNickname, updateFriendNickname.friendNickname);
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.id) * 31;
            String str = this.friendNickname;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "UpdateFriendNickname(id=" + this.id + ", friendNickname=" + this.friendNickname + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$x, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"LPr/d$x;", "LPr/d;", "", "", "ids", "", "isHidden", "<init>", "(Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Z", "()Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateHidden implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isHidden;

        public UpdateHidden(List<Long> list, boolean z) {
            Intrinsics.j(list, "ids");
            this.ids = list;
            this.isHidden = z;
        }

        public final List<Long> a() {
            return this.ids;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsHidden() {
            return this.isHidden;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateHidden)) {
                return false;
            }
            UpdateHidden updateHidden = (UpdateHidden) other;
            return Intrinsics.e(this.ids, updateHidden.ids) && this.isHidden == updateHidden.isHidden;
        }

        public int hashCode() {
            return (this.ids.hashCode() * 31) + Boolean.hashCode(this.isHidden);
        }

        public String toString() {
            return "UpdateHidden(ids=" + this.ids + ", isHidden=" + this.isHidden + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$y, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"LPr/d$y;", "LPr/d;", "", "", "ids", "seenAt", "<init>", "(Ljava/util/List;J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "J", "()J", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateNewBadgeSeenAt implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long seenAt;

        public UpdateNewBadgeSeenAt(List<Long> list, long j) {
            Intrinsics.j(list, "ids");
            this.ids = list;
            this.seenAt = j;
        }

        public final List<Long> a() {
            return this.ids;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getSeenAt() {
            return this.seenAt;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateNewBadgeSeenAt)) {
                return false;
            }
            UpdateNewBadgeSeenAt updateNewBadgeSeenAt = (UpdateNewBadgeSeenAt) other;
            return Intrinsics.e(this.ids, updateNewBadgeSeenAt.ids) && this.seenAt == updateNewBadgeSeenAt.seenAt;
        }

        public int hashCode() {
            return (this.ids.hashCode() * 31) + Long.hashCode(this.seenAt);
        }

        public String toString() {
            return "UpdateNewBadgeSeenAt(ids=" + this.ids + ", seenAt=" + this.seenAt + ")";
        }
    }

    /* JADX INFO: renamed from: Pr.d$z, reason: from toString */
    /* JADX INFO: compiled from: SyncEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"LPr/d$z;", "LPr/d;", "", "", "ids", "updatedAt", "<init>", "(Ljava/util/List;J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "J", "()J", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateNewBadgeUpdatedAt implements d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Long> ids;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long updatedAt;

        public UpdateNewBadgeUpdatedAt(List<Long> list, long j) {
            Intrinsics.j(list, "ids");
            this.ids = list;
            this.updatedAt = j;
        }

        public final List<Long> a() {
            return this.ids;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getUpdatedAt() {
            return this.updatedAt;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateNewBadgeUpdatedAt)) {
                return false;
            }
            UpdateNewBadgeUpdatedAt updateNewBadgeUpdatedAt = (UpdateNewBadgeUpdatedAt) other;
            return Intrinsics.e(this.ids, updateNewBadgeUpdatedAt.ids) && this.updatedAt == updateNewBadgeUpdatedAt.updatedAt;
        }

        public int hashCode() {
            return (this.ids.hashCode() * 31) + Long.hashCode(this.updatedAt);
        }

        public String toString() {
            return "UpdateNewBadgeUpdatedAt(ids=" + this.ids + ", updatedAt=" + this.updatedAt + ")";
        }
    }
}
