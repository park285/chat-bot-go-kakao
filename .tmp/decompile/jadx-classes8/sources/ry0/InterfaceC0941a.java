package ry0;

import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q80.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnotherAccountNonMaskingUiState.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"LQ80/a;", "", "a", "b", "LQ80/a$a;", "LQ80/a$b;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC0941a {

    /* JADX INFO: renamed from: Q80.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnotherAccountNonMaskingUiState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LQ80/a$a;", "LQ80/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class C0122a implements InterfaceC0941a {
        public static final C0122a a = new C0122a();

        public boolean equals(Object other) {
            return this == other || (other instanceof C0122a);
        }

        public int hashCode() {
            return -1038862787;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: Q80.a$b, reason: from toString */
    /* JADX INFO: compiled from: AnotherAccountNonMaskingUiState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LQ80/a$b;", "LQ80/a;", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "sameCiAccountMeEntity", "<init>", "(Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "()Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success implements InterfaceC0941a {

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
