package ry0;

import O80.SameCiAccountAuthRequestEntity;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T80.E, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiRegistrationInfoUiState.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"LT80/E;", "", "b", "d", "c", "a", "LT80/E$a;", "LT80/E$b;", "LT80/E$c;", "LT80/E$d;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1012E {

    /* JADX INFO: renamed from: T80.E$a, reason: from toString */
    /* JADX INFO: compiled from: SameCiRegistrationInfoUiState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LT80/E$a;", "LT80/E;", "LO80/a;", "entity", "<init>", "(LO80/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO80/a;", "()LO80/a;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Deactivate implements InterfaceC1012E {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final SameCiAccountAuthRequestEntity entity;

        /* JADX WARN: Illegal instructions before constructor call */
        public Deactivate() {
            SameCiAccountAuthRequestEntity sameCiAccountAuthRequestEntity = null;
            this(sameCiAccountAuthRequestEntity, 1, sameCiAccountAuthRequestEntity);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SameCiAccountAuthRequestEntity getEntity() {
            return this.entity;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Deactivate) && Intrinsics.e(this.entity, ((Deactivate) other).entity);
        }

        public int hashCode() {
            SameCiAccountAuthRequestEntity sameCiAccountAuthRequestEntity = this.entity;
            if (sameCiAccountAuthRequestEntity == null) {
                return 0;
            }
            return sameCiAccountAuthRequestEntity.hashCode();
        }

        public String toString() {
            return "Deactivate(entity=" + this.entity + ")";
        }

        public Deactivate(SameCiAccountAuthRequestEntity sameCiAccountAuthRequestEntity) {
            this.entity = sameCiAccountAuthRequestEntity;
        }

        public /* synthetic */ Deactivate(SameCiAccountAuthRequestEntity sameCiAccountAuthRequestEntity, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : sameCiAccountAuthRequestEntity);
        }
    }

    /* JADX INFO: renamed from: T80.E$b */
    /* JADX INFO: compiled from: SameCiRegistrationInfoUiState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LT80/E$b;", "LT80/E;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class b implements InterfaceC1012E {
        public static final b a = new b();

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -711610862;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: T80.E$c, reason: from toString */
    /* JADX INFO: compiled from: SameCiRegistrationInfoUiState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\t¨\u0006\u0016"}, d2 = {"LT80/E$c;", "LT80/E;", "", "showDialog", "", "message", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/lang/String;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SignupLimitGuide implements InterfaceC1012E {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean showDialog;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String message;

        /* JADX WARN: Illegal instructions before constructor call */
        public SignupLimitGuide() {
            String str = null;
            this(false, str, 3, str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getShowDialog() {
            return this.showDialog;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignupLimitGuide)) {
                return false;
            }
            SignupLimitGuide signupLimitGuide = (SignupLimitGuide) other;
            return this.showDialog == signupLimitGuide.showDialog && Intrinsics.e(this.message, signupLimitGuide.message);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.showDialog) * 31) + this.message.hashCode();
        }

        public String toString() {
            return "SignupLimitGuide(showDialog=" + this.showDialog + ", message=" + this.message + ")";
        }

        public SignupLimitGuide(boolean z, String str) {
            Intrinsics.j(str, "message");
            this.showDialog = z;
            this.message = str;
        }

        public /* synthetic */ SignupLimitGuide(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str);
        }
    }

    /* JADX INFO: renamed from: T80.E$d, reason: from toString */
    /* JADX INFO: compiled from: SameCiRegistrationInfoUiState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LT80/E$d;", "LT80/E;", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "sameCiAccountMeEntity", "<init>", "(Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "()Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success implements InterfaceC1012E {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final SameCiAccountMeEntity sameCiAccountMeEntity;

        public Success(SameCiAccountMeEntity sameCiAccountMeEntity) {
            Intrinsics.j(sameCiAccountMeEntity, "sameCiAccountMeEntity");
            this.sameCiAccountMeEntity = sameCiAccountMeEntity;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SameCiAccountMeEntity getSameCiAccountMeEntity() {
            return this.sameCiAccountMeEntity;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.e(this.sameCiAccountMeEntity, ((Success) other).sameCiAccountMeEntity);
        }

        public int hashCode() {
            return this.sameCiAccountMeEntity.hashCode();
        }

        public String toString() {
            return "Success(sameCiAccountMeEntity=" + this.sameCiAccountMeEntity + ")";
        }
    }
}
