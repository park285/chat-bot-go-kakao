package ry0;

import android.webkit.MimeTypeMap;
import com.kakao.talk.activity.friend.picker.model.PickerTitle;
import com.kakao.talk.commerce.ui.picker.chatroom.CommerceChatRoomPickerParams;
import com.kakao.talk.commerce.ui.picker.friend.CommerceFriendPickerParams;
import java.io.File;
import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi.g;
import ry0.C1064B;
import ry0.C1083h;

/* JADX INFO: renamed from: pp.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\r\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u0082\u0001\r\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lpp/a;", "", "d", "g", "m", "l", "i", "j", "k", "a", "c", "e", "f", "h", "b", "Lpp/a$a;", "Lpp/a$b;", "Lpp/a$c;", "Lpp/a$d;", "Lpp/a$e;", "Lpp/a$f;", "Lpp/a$g;", "Lpp/a$h;", "Lpp/a$i;", "Lpp/a$j;", "Lpp/a$k;", "Lpp/a$l;", "Lpp/a$m;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC3038a {

    /* JADX INFO: renamed from: pp.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lpp/a$a;", "Lpp/a;", "", "schemeId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CallBackNoNativeHeaderHost implements InterfaceC3038a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String schemeId;

        public CallBackNoNativeHeaderHost(String str) {
            Intrinsics.j(str, "schemeId");
            this.schemeId = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSchemeId() {
            return this.schemeId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CallBackNoNativeHeaderHost) && Intrinsics.e(this.schemeId, ((CallBackNoNativeHeaderHost) other).schemeId);
        }

        public int hashCode() {
            return this.schemeId.hashCode();
        }

        public String toString() {
            return "CallBackNoNativeHeaderHost(schemeId=" + this.schemeId + ")";
        }
    }

    /* JADX INFO: renamed from: pp.a$b, reason: from toString */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Lpp/a$b;", "Lpp/a;", "", "schemeId", "", "startSec", "videoUrl", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "J", "()J", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CallPipClose implements InterfaceC3038a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String schemeId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long startSec;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String videoUrl;

        public CallPipClose(String str, long j, String str2) {
            Intrinsics.j(str, "schemeId");
            this.schemeId = str;
            this.startSec = j;
            this.videoUrl = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSchemeId() {
            return this.schemeId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getStartSec() {
            return this.startSec;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getVideoUrl() {
            return this.videoUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CallPipClose)) {
                return false;
            }
            CallPipClose callPipClose = (CallPipClose) other;
            return Intrinsics.e(this.schemeId, callPipClose.schemeId) && this.startSec == callPipClose.startSec && Intrinsics.e(this.videoUrl, callPipClose.videoUrl);
        }

        public int hashCode() {
            int iHashCode = ((this.schemeId.hashCode() * 31) + Long.hashCode(this.startSec)) * 31;
            String str = this.videoUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "CallPipClose(schemeId=" + this.schemeId + ", startSec=" + this.startSec + ", videoUrl=" + this.videoUrl + ")";
        }
    }

    /* JADX INFO: renamed from: pp.a$c, reason: from toString */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, d2 = {"Lpp/a$c;", "Lpp/a;", "", "schemeId", "downloadUrl", "", "showToast", "Lpp/a$c$a;", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLpp/a$c$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "Z", "()Z", "d", "Lpp/a$c$a;", "()Lpp/a$c$a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DownloadMedia implements InterfaceC3038a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String schemeId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String downloadUrl;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean showToast;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final EnumC0459a type;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: pp.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lpp/a$c$a;", "", "<init>", "(Ljava/lang/String;I)V", "", "downloadUrl", "Ljava/io/File;", "getExternalStorageFile", "(Ljava/lang/String;)Ljava/io/File;", "getExtension", "(Ljava/lang/String;)Ljava/lang/String;", "", "getExtensions", "()[Ljava/lang/String;", "extensions", "IMAGE", "VIDEO", "AUDIO", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class EnumC0459a {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ EnumC0459a[] $VALUES;
            public static final EnumC0459a IMAGE = new b("IMAGE", 0);
            public static final EnumC0459a VIDEO = new C0461c("VIDEO", 1);
            public static final EnumC0459a AUDIO = new C0460a("AUDIO", 2);

            /* JADX INFO: renamed from: pp.a$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
            @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"com/kakao/talk/commerce/base/BaseCommerceViewEvent.DownloadMedia.Type.AUDIO", "Lpp/a$c$a;", "", "downloadUrl", "Ljava/io/File;", "getExternalStorageFile", "(Ljava/lang/String;)Ljava/io/File;", "", "C", "[Ljava/lang/String;", "getExtensions", "()[Ljava/lang/String;", "extensions", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class C0460a extends EnumC0459a {

                /* JADX INFO: renamed from: C, reason: from kotlin metadata */
                public final String[] extensions;

                public C0460a(String str, int i) {
                    super(str, i, null);
                    this.extensions = C1083h.a.h();
                }

                @Override // ry0.InterfaceC3038a.DownloadMedia.EnumC0459a
                public String[] getExtensions() {
                    return this.extensions;
                }

                @Override // ry0.InterfaceC3038a.DownloadMedia.EnumC0459a
                public File getExternalStorageFile(String downloadUrl) {
                    Intrinsics.j(downloadUrl, "downloadUrl");
                    return C1064B.a.u(getExtension(downloadUrl));
                }
            }

            /* JADX INFO: renamed from: pp.a$c$a$b */
            /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
            @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"com/kakao/talk/commerce/base/BaseCommerceViewEvent.DownloadMedia.Type.IMAGE", "Lpp/a$c$a;", "", "downloadUrl", "Ljava/io/File;", "getExternalStorageFile", "(Ljava/lang/String;)Ljava/io/File;", "", "C", "[Ljava/lang/String;", "getExtensions", "()[Ljava/lang/String;", "extensions", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class b extends EnumC0459a {

                /* JADX INFO: renamed from: C, reason: from kotlin metadata */
                public final String[] extensions;

                public b(String str, int i) {
                    super(str, i, null);
                    this.extensions = C1083h.a.e();
                }

                @Override // ry0.InterfaceC3038a.DownloadMedia.EnumC0459a
                public String[] getExtensions() {
                    return this.extensions;
                }

                @Override // ry0.InterfaceC3038a.DownloadMedia.EnumC0459a
                public File getExternalStorageFile(String downloadUrl) {
                    Intrinsics.j(downloadUrl, "downloadUrl");
                    return C1064B.F(C1064B.a, null, getExtension(downloadUrl), 1, null);
                }
            }

            /* JADX INFO: renamed from: pp.a$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
            @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"com/kakao/talk/commerce/base/BaseCommerceViewEvent.DownloadMedia.Type.VIDEO", "Lpp/a$c$a;", "", "downloadUrl", "Ljava/io/File;", "getExternalStorageFile", "(Ljava/lang/String;)Ljava/io/File;", "", "C", "[Ljava/lang/String;", "getExtensions", "()[Ljava/lang/String;", "extensions", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class C0461c extends EnumC0459a {

                /* JADX INFO: renamed from: C, reason: from kotlin metadata */
                public final String[] extensions;

                public C0461c(String str, int i) {
                    super(str, i, null);
                    this.extensions = C1083h.a.l();
                }

                @Override // ry0.InterfaceC3038a.DownloadMedia.EnumC0459a
                public String[] getExtensions() {
                    return this.extensions;
                }

                @Override // ry0.InterfaceC3038a.DownloadMedia.EnumC0459a
                public File getExternalStorageFile(String downloadUrl) {
                    Intrinsics.j(downloadUrl, "downloadUrl");
                    return C1064B.a.M(getExtension(downloadUrl));
                }
            }

            private static final /* synthetic */ EnumC0459a[] $values() {
                return new EnumC0459a[]{IMAGE, VIDEO, AUDIO};
            }

            static {
                EnumC0459a[] enumC0459aArr$values = $values();
                $VALUES = enumC0459aArr$values;
                $ENTRIES = EnumEntriesKt.a(enumC0459aArr$values);
            }

            public /* synthetic */ EnumC0459a(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, i);
            }

            public static EnumEntries<EnumC0459a> getEntries() {
                return $ENTRIES;
            }

            public static EnumC0459a valueOf(String str) {
                return (EnumC0459a) Enum.valueOf(EnumC0459a.class, str);
            }

            public static EnumC0459a[] values() {
                return (EnumC0459a[]) $VALUES.clone();
            }

            public final String getExtension(String downloadUrl) {
                Intrinsics.j(downloadUrl, "downloadUrl");
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(URLDecoder.decode(downloadUrl, "UTF-8"));
                Intrinsics.i(fileExtensionFromUrl, "getFileExtensionFromUrl(...)");
                return fileExtensionFromUrl;
            }

            public abstract String[] getExtensions();

            public abstract File getExternalStorageFile(String downloadUrl);

            private EnumC0459a(String str, int i) {
            }
        }

        public DownloadMedia(String str, String str2, boolean z, EnumC0459a enumC0459a) {
            Intrinsics.j(str, "schemeId");
            Intrinsics.j(str2, "downloadUrl");
            Intrinsics.j(enumC0459a, "type");
            this.schemeId = str;
            this.downloadUrl = str2;
            this.showToast = z;
            this.type = enumC0459a;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDownloadUrl() {
            return this.downloadUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSchemeId() {
            return this.schemeId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getShowToast() {
            return this.showToast;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final EnumC0459a getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadMedia)) {
                return false;
            }
            DownloadMedia downloadMedia = (DownloadMedia) other;
            return Intrinsics.e(this.schemeId, downloadMedia.schemeId) && Intrinsics.e(this.downloadUrl, downloadMedia.downloadUrl) && this.showToast == downloadMedia.showToast && this.type == downloadMedia.type;
        }

        public int hashCode() {
            return (((((this.schemeId.hashCode() * 31) + this.downloadUrl.hashCode()) * 31) + Boolean.hashCode(this.showToast)) * 31) + this.type.hashCode();
        }

        public String toString() {
            return "DownloadMedia(schemeId=" + this.schemeId + ", downloadUrl=" + this.downloadUrl + ", showToast=" + this.showToast + ", type=" + this.type + ")";
        }
    }

    /* JADX INFO: renamed from: pp.a$d */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lpp/a$d;", "Lpp/a;", "<init>", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements InterfaceC3038a {
        public static final d a = new d();
    }

    /* JADX INFO: renamed from: pp.a$e, reason: from toString */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"Lpp/a$e;", "Lpp/a;", "", "schemeId", "Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;", "params", "<init>", "(Ljava/lang/String;Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;", "()Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FriendPicker implements InterfaceC3038a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String schemeId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final CommerceFriendPickerParams params;

        public FriendPicker(String str, CommerceFriendPickerParams commerceFriendPickerParams) {
            Intrinsics.j(str, "schemeId");
            Intrinsics.j(commerceFriendPickerParams, "params");
            this.schemeId = str;
            this.params = commerceFriendPickerParams;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CommerceFriendPickerParams getParams() {
            return this.params;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSchemeId() {
            return this.schemeId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FriendPicker)) {
                return false;
            }
            FriendPicker friendPicker = (FriendPicker) other;
            return Intrinsics.e(this.schemeId, friendPicker.schemeId) && Intrinsics.e(this.params, friendPicker.params);
        }

        public int hashCode() {
            return (this.schemeId.hashCode() * 31) + this.params.hashCode();
        }

        public String toString() {
            return "FriendPicker(schemeId=" + this.schemeId + ", params=" + this.params + ")";
        }
    }

    /* JADX INFO: renamed from: pp.a$f, reason: from toString */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\t¨\u0006\u0016"}, d2 = {"Lpp/a$f;", "Lpp/a;", "", "stickerImage", "topColor", "bottomColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InstagramShare implements InterfaceC3038a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String stickerImage;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String topColor;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String bottomColor;

        public InstagramShare(String str, String str2, String str3) {
            Intrinsics.j(str, "stickerImage");
            this.stickerImage = str;
            this.topColor = str2;
            this.bottomColor = str3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getBottomColor() {
            return this.bottomColor;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getStickerImage() {
            return this.stickerImage;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTopColor() {
            return this.topColor;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstagramShare)) {
                return false;
            }
            InstagramShare instagramShare = (InstagramShare) other;
            return Intrinsics.e(this.stickerImage, instagramShare.stickerImage) && Intrinsics.e(this.topColor, instagramShare.topColor) && Intrinsics.e(this.bottomColor, instagramShare.bottomColor);
        }

        public int hashCode() {
            int iHashCode = this.stickerImage.hashCode() * 31;
            String str = this.topColor;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.bottomColor;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "InstagramShare(stickerImage=" + this.stickerImage + ", topColor=" + this.topColor + ", bottomColor=" + this.bottomColor + ")";
        }
    }

    /* JADX INFO: renamed from: pp.a$g, reason: from toString */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lpp/a$g;", "Lpp/a;", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LoadCommerceAuthUrl implements InterfaceC3038a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String url;

        public LoadCommerceAuthUrl(String str) {
            Intrinsics.j(str, "url");
            this.url = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadCommerceAuthUrl) && Intrinsics.e(this.url, ((LoadCommerceAuthUrl) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return "LoadCommerceAuthUrl(url=" + this.url + ")";
        }
    }

    /* JADX INFO: renamed from: pp.a$h, reason: from toString */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lpp/a$h;", "Lpp/a;", "", "videoUrl", "returnUrl", "", "closeWebView", "openUrl", "isMute", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "c", "Z", "()Z", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Pip implements InterfaceC3038a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String videoUrl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String returnUrl;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean closeWebView;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String openUrl;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean isMute;

        public Pip(String str, String str2, boolean z, String str3, boolean z2) {
            Intrinsics.j(str, "videoUrl");
            Intrinsics.j(str2, "returnUrl");
            this.videoUrl = str;
            this.returnUrl = str2;
            this.closeWebView = z;
            this.openUrl = str3;
            this.isMute = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getCloseWebView() {
            return this.closeWebView;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOpenUrl() {
            return this.openUrl;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getReturnUrl() {
            return this.returnUrl;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getVideoUrl() {
            return this.videoUrl;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsMute() {
            return this.isMute;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pip)) {
                return false;
            }
            Pip pip = (Pip) other;
            return Intrinsics.e(this.videoUrl, pip.videoUrl) && Intrinsics.e(this.returnUrl, pip.returnUrl) && this.closeWebView == pip.closeWebView && Intrinsics.e(this.openUrl, pip.openUrl) && this.isMute == pip.isMute;
        }

        public int hashCode() {
            int iHashCode = ((((this.videoUrl.hashCode() * 31) + this.returnUrl.hashCode()) * 31) + Boolean.hashCode(this.closeWebView)) * 31;
            String str = this.openUrl;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isMute);
        }

        public String toString() {
            return "Pip(videoUrl=" + this.videoUrl + ", returnUrl=" + this.returnUrl + ", closeWebView=" + this.closeWebView + ", openUrl=" + this.openUrl + ", isMute=" + this.isMute + ")";
        }
    }

    /* JADX INFO: renamed from: pp.a$i, reason: from toString */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lpp/a$i;", "Lpp/a;", "", "shouldVisible", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetWebViewAsVisible implements InterfaceC3038a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean shouldVisible;

        public SetWebViewAsVisible(boolean z) {
            this.shouldVisible = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getShouldVisible() {
            return this.shouldVisible;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetWebViewAsVisible) && this.shouldVisible == ((SetWebViewAsVisible) other).shouldVisible;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldVisible);
        }

        public String toString() {
            return "SetWebViewAsVisible(shouldVisible=" + this.shouldVisible + ")";
        }
    }

    /* JADX INFO: renamed from: pp.a$j, reason: from toString */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"Lpp/a$j;", "Lpp/a;", "", "schemeId", "Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;", "params", "<init>", "(Ljava/lang/String;Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;", "()Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StartCommerceChatRoomPicker implements InterfaceC3038a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String schemeId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final CommerceChatRoomPickerParams params;

        public StartCommerceChatRoomPicker(String str, CommerceChatRoomPickerParams commerceChatRoomPickerParams) {
            Intrinsics.j(str, "schemeId");
            Intrinsics.j(commerceChatRoomPickerParams, "params");
            this.schemeId = str;
            this.params = commerceChatRoomPickerParams;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CommerceChatRoomPickerParams getParams() {
            return this.params;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSchemeId() {
            return this.schemeId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartCommerceChatRoomPicker)) {
                return false;
            }
            StartCommerceChatRoomPicker startCommerceChatRoomPicker = (StartCommerceChatRoomPicker) other;
            return Intrinsics.e(this.schemeId, startCommerceChatRoomPicker.schemeId) && Intrinsics.e(this.params, startCommerceChatRoomPicker.params);
        }

        public int hashCode() {
            return (this.schemeId.hashCode() * 31) + this.params.hashCode();
        }

        public String toString() {
            return "StartCommerceChatRoomPicker(schemeId=" + this.schemeId + ", params=" + this.params + ")";
        }
    }

    /* JADX INFO: renamed from: pp.a$k, reason: from toString */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b\u001c\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010&\u001a\u0004\b \u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b\u0019\u0010)¨\u0006*"}, d2 = {"Lpp/a$k;", "Lpp/a;", "", "schemeId", "Loi/g;", "tab", "Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;", "title", "", "focus", "Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;", "friendPickerParams", "Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;", "chatRoomPickerParams", "<init>", "(Ljava/lang/String;Loi/g;Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;ZLcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "Loi/g;", "e", "()Loi/g;", "c", "Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;", "f", "()Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;", "Z", "()Z", "Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;", "()Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;", "Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;", "()Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StartCommerceTabPicker implements InterfaceC3038a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String schemeId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final g tab;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final PickerTitle title;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean focus;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final CommerceFriendPickerParams friendPickerParams;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final CommerceChatRoomPickerParams chatRoomPickerParams;

        public StartCommerceTabPicker(String str, g gVar, PickerTitle pickerTitle, boolean z, CommerceFriendPickerParams commerceFriendPickerParams, CommerceChatRoomPickerParams commerceChatRoomPickerParams) {
            Intrinsics.j(str, "schemeId");
            Intrinsics.j(gVar, "tab");
            Intrinsics.j(commerceFriendPickerParams, "friendPickerParams");
            Intrinsics.j(commerceChatRoomPickerParams, "chatRoomPickerParams");
            this.schemeId = str;
            this.tab = gVar;
            this.title = pickerTitle;
            this.focus = z;
            this.friendPickerParams = commerceFriendPickerParams;
            this.chatRoomPickerParams = commerceChatRoomPickerParams;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CommerceChatRoomPickerParams getChatRoomPickerParams() {
            return this.chatRoomPickerParams;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getFocus() {
            return this.focus;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final CommerceFriendPickerParams getFriendPickerParams() {
            return this.friendPickerParams;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSchemeId() {
            return this.schemeId;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final g getTab() {
            return this.tab;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartCommerceTabPicker)) {
                return false;
            }
            StartCommerceTabPicker startCommerceTabPicker = (StartCommerceTabPicker) other;
            return Intrinsics.e(this.schemeId, startCommerceTabPicker.schemeId) && this.tab == startCommerceTabPicker.tab && Intrinsics.e(this.title, startCommerceTabPicker.title) && this.focus == startCommerceTabPicker.focus && Intrinsics.e(this.friendPickerParams, startCommerceTabPicker.friendPickerParams) && Intrinsics.e(this.chatRoomPickerParams, startCommerceTabPicker.chatRoomPickerParams);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final PickerTitle getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iHashCode = ((this.schemeId.hashCode() * 31) + this.tab.hashCode()) * 31;
            PickerTitle pickerTitle = this.title;
            return ((((((iHashCode + (pickerTitle == null ? 0 : pickerTitle.hashCode())) * 31) + Boolean.hashCode(this.focus)) * 31) + this.friendPickerParams.hashCode()) * 31) + this.chatRoomPickerParams.hashCode();
        }

        public String toString() {
            return "StartCommerceTabPicker(schemeId=" + this.schemeId + ", tab=" + this.tab + ", title=" + this.title + ", focus=" + this.focus + ", friendPickerParams=" + this.friendPickerParams + ", chatRoomPickerParams=" + this.chatRoomPickerParams + ")";
        }
    }

    /* JADX INFO: renamed from: pp.a$l */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lpp/a$l;", "Lpp/a;", "<init>", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class l implements InterfaceC3038a {
        public static final l a = new l();
    }

    /* JADX INFO: renamed from: pp.a$m */
    /* JADX INFO: compiled from: BaseCommerceViewEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lpp/a$m;", "Lpp/a;", "<init>", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class m implements InterfaceC3038a {
        public static final m a = new m();
    }
}
