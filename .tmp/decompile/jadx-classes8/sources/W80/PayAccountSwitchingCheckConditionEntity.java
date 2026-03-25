package W80;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W80.e, reason: from toString */
/* JADX INFO: compiled from: PayAccountSwitchingEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"LW80/e;", "", "", "enableQuickSwitch", "", "LW80/e$a;", "notAvailableList", "<init>", "(ZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "Ljava/util/List;", "()Ljava/util/List;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PayAccountSwitchingCheckConditionEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean enableQuickSwitch;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<NotAvailableServiceEntity> notAvailableList;

    /* JADX INFO: renamed from: W80.e$a, reason: from toString */
    /* JADX INFO: compiled from: PayAccountSwitchingEntity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u001b"}, d2 = {"LW80/e$a;", "", "", "serviceCode", "serviceName", "reason", "solution", "linkUrl", "linkText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "e", "c", "f", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NotAvailableServiceEntity {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String serviceCode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String serviceName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String reason;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String solution;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String linkUrl;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final String linkText;

        public NotAvailableServiceEntity(String str, String str2, String str3, String str4, String str5, String str6) {
            Intrinsics.j(str, "serviceCode");
            Intrinsics.j(str2, "serviceName");
            Intrinsics.j(str3, "reason");
            Intrinsics.j(str4, "solution");
            this.serviceCode = str;
            this.serviceName = str2;
            this.reason = str3;
            this.solution = str4;
            this.linkUrl = str5;
            this.linkText = str6;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLinkText() {
            return this.linkText;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLinkUrl() {
            return this.linkUrl;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getServiceCode() {
            return this.serviceCode;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getServiceName() {
            return this.serviceName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotAvailableServiceEntity)) {
                return false;
            }
            NotAvailableServiceEntity notAvailableServiceEntity = (NotAvailableServiceEntity) other;
            return Intrinsics.e(this.serviceCode, notAvailableServiceEntity.serviceCode) && Intrinsics.e(this.serviceName, notAvailableServiceEntity.serviceName) && Intrinsics.e(this.reason, notAvailableServiceEntity.reason) && Intrinsics.e(this.solution, notAvailableServiceEntity.solution) && Intrinsics.e(this.linkUrl, notAvailableServiceEntity.linkUrl) && Intrinsics.e(this.linkText, notAvailableServiceEntity.linkText);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSolution() {
            return this.solution;
        }

        public int hashCode() {
            int iHashCode = ((((((this.serviceCode.hashCode() * 31) + this.serviceName.hashCode()) * 31) + this.reason.hashCode()) * 31) + this.solution.hashCode()) * 31;
            String str = this.linkUrl;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.linkText;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "NotAvailableServiceEntity(serviceCode=" + this.serviceCode + ", serviceName=" + this.serviceName + ", reason=" + this.reason + ", solution=" + this.solution + ", linkUrl=" + this.linkUrl + ", linkText=" + this.linkText + ")";
        }
    }

    public PayAccountSwitchingCheckConditionEntity(boolean z, List<NotAvailableServiceEntity> list) {
        Intrinsics.j(list, "notAvailableList");
        this.enableQuickSwitch = z;
        this.notAvailableList = list;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getEnableQuickSwitch() {
        return this.enableQuickSwitch;
    }

    public final List<NotAvailableServiceEntity> b() {
        return this.notAvailableList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayAccountSwitchingCheckConditionEntity)) {
            return false;
        }
        PayAccountSwitchingCheckConditionEntity payAccountSwitchingCheckConditionEntity = (PayAccountSwitchingCheckConditionEntity) other;
        return this.enableQuickSwitch == payAccountSwitchingCheckConditionEntity.enableQuickSwitch && Intrinsics.e(this.notAvailableList, payAccountSwitchingCheckConditionEntity.notAvailableList);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.enableQuickSwitch) * 31) + this.notAvailableList.hashCode();
    }

    public String toString() {
        return "PayAccountSwitchingCheckConditionEntity(enableQuickSwitch=" + this.enableQuickSwitch + ", notAvailableList=" + this.notAvailableList + ")";
    }
}
