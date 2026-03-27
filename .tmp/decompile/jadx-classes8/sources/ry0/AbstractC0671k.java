package ry0;

import Ao.d;
import Es.a;
import Op.c;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.kakao.talk.activity.chatroom.picker.ForwardLinkData;
import com.kakao.talk.activity.main.MainActivity;
import com.kakao.talk.connection.exception.ConnectValidationException;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.model.kakaolink.KakaoLinkSpec;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.util.l;
import em.t;
import iy0.s;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import ry0.EnumC3281b;

/* JADX INFO: renamed from: Fp.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Connection.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b'\u0018\u0000 $2\u00020\u0001:\u0002\u001c\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u00020\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"LFp/k;", "", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Landroid/content/Context;", "context", "i", "(Landroid/content/Context;)Landroid/content/Intent;", "Landroid/util/SparseArray;", "LOp/c;", "chatLogTypeList", "", "Landroid/net/Uri;", "uriList", "", "n", "(Landroid/util/SparseArray;Ljava/util/List;)V", "LFp/k$b;", "type", "uri", "g", "(LFp/k$b;Landroid/net/Uri;)LFp/k$b;", "a", "Landroid/content/Intent;", "h", "()Landroid/content/Intent;", "b", "LFp/k$b;", "j", "()LFp/k$b;", "o", "(LFp/k$b;)V", "k", "()Landroid/net/Uri;", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class AbstractC0671k {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Intent intent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public b type;

    /* JADX INFO: renamed from: Fp.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Connection.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\bJ'\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010#\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010$\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010!R\u0014\u0010%\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010!R\u0014\u0010&\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010!R\u0014\u0010'\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010!R\u0014\u0010(\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010!R\u0014\u0010)\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010!R\u0014\u0010*\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010!R\u0014\u0010+\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010!R\u0014\u0010,\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010!R\u0014\u0010-\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010!R\u0014\u0010.\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010!R\u0014\u0010/\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010!R\u0014\u00100\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010!R\u0014\u00101\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010!R\u0014\u00102\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010!R\u0014\u00103\u001a\u00020\u001f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010!¨\u00064"}, d2 = {"LFp/k$a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "LFp/k;", "j", "(Landroid/content/Intent;)LFp/k;", "parcelIntent", "i", "", "a", "(Landroid/content/Intent;)Z", "LFp/H;", "f", "(Landroid/content/Intent;)LFp/H;", "LFp/F;", "e", "(Landroid/content/Intent;)LFp/F;", "LFp/D;", "g", "(Landroid/content/Intent;)LFp/D;", "h", "d", "b", "baseIntent", "", "subIntents", "c", "(Landroid/content/Intent;Ljava/util/List;)LFp/k;", "", "ACTION_SEND_CHAT_MESSAGE", "Ljava/lang/String;", "ACTION_SEND_LINK_MESSAGE", "EXTRA_CHAT_LOG_ID", "EXTRA_IS_CHAT_LOG_SENDER", "EXTRA_CHAT_LOG_SCRAP_URL", "EXTRA_CHAT_MESSAGE", "EXTRA_CHAT_ATTACHMENT", "EXTRA_CHAT_MESSAGE_TYPE_VALUE", "EXTRA_CHAT_FORWARD_EXTRA_KEY", "EXTRA_DRAWER_FORWARD", "EXTRA_DRIVE_FORWARD", "EXTRA_WAREHOUSE_FORWARD", "EXTRA_FROM_CHATROOM_ID", "EXTRA_FORCE_RE_UPLOAD", "ACTION_SEND_INTENT", "ACTION_TYPE_SEND", "ACTION_ENTER_CHATROOM", "EXTRA_SHORTFORM_FORWARD", "EXTRA_COMMUNITY_THREAD_INFO", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: Fp.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Connection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0026a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.Text.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.Location.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.Contact.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.File.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.Audio.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[b.Image.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[b.Video.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Intent intent) {
            Intrinsics.j(intent, "intent");
            return d.f(c.INSTANCE.b(intent.getIntExtra("EXTRA_CHAT_MESSAGE_TYPE_VALUE", 0))) && intent.hasExtra("EXTRA_CHAT_FORWARD_EXTRA_KEY");
        }

        public final AbstractC0671k b(Intent parcelIntent) throws KakaoLinkSpec.KakaoLinkParseException, ConnectValidationException {
            String action = parcelIntent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != -953367588) {
                    if (iHashCode == -761061762 && action.equals("com.kakao.talk.action.ACTION_SEND_LINK_MESSAGE")) {
                        return new C0687r(parcelIntent);
                    }
                } else if (action.equals("com.kakao.talk.action.ACTION_SEND_CHAT_MESSAGE")) {
                    return parcelIntent.getIntExtra("EXTRA_CHAT_MESSAGE_TYPE_VALUE", 0) == c.Universal.getValue() ? new C0650K(parcelIntent) : new C0673m(parcelIntent);
                }
            }
            Uri data = parcelIntent.getData();
            if (Intrinsics.e(data != null ? data.getScheme() : null, "kakaolink")) {
                return new C0687r(parcelIntent);
            }
            Bundle extras = parcelIntent.getExtras();
            if (extras != null && extras.getBoolean("EXTRA_SHORTFORM_FORWARD")) {
                return new C0643G(parcelIntent);
            }
            if (parcelIntent.getIntExtra("EXTRA_CHAT_MESSAGE_TYPE_VALUE", 0) == c.Universal.getValue()) {
                return new C0650K(parcelIntent);
            }
            if (parcelIntent.hasExtra("EXTRA_COMMUNITY_THREAD_INFO")) {
                return new C0674n(parcelIntent);
            }
            AbstractC0647H abstractC0647HF = f(parcelIntent);
            return abstractC0647HF != null ? abstractC0647HF : i(parcelIntent);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.model.kakaolink.KakaoLinkSpec$KakaoLinkParseException */
        public final AbstractC0671k c(Intent baseIntent, List<? extends Intent> subIntents) throws KakaoLinkSpec.KakaoLinkParseException, ConnectValidationException {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = subIntents.iterator();
            while (it.hasNext()) {
                AbstractC0671k abstractC0671kB = AbstractC0671k.INSTANCE.b((Intent) it.next());
                if (abstractC0671kB != null) {
                    arrayList.add(abstractC0671kB);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (!(((AbstractC0671k) it2.next()) instanceof InterfaceC0669i)) {
                        if (!arrayList.isEmpty()) {
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                if (((AbstractC0671k) it3.next()) instanceof InterfaceC0670j) {
                                    return new C0688s(baseIntent, arrayList);
                                }
                            }
                        }
                        return null;
                    }
                }
            }
            return new C0690u(baseIntent, arrayList);
        }

        public final C0640D d(Intent intent) {
            if (!intent.hasExtra("android.intent.extra.shortcut.ID")) {
                return new C0640D(intent, 0, 2, null);
            }
            String stringExtra = intent.getStringExtra("android.intent.extra.shortcut.ID");
            Intrinsics.g(stringExtra);
            intent.putExtra("key_chatroom_id", Long.parseLong(stringExtra));
            return new C0641E(intent);
        }

        public final C0642F e(Intent intent) {
            if (intent.hasExtra("chatRoomId")) {
                return new C0642F(intent);
            }
            return null;
        }

        @JvmStatic
        public final AbstractC0647H f(Intent intent) {
            Intrinsics.j(intent, "intent");
            intent.setExtrasClassLoader(ForwardLinkData.class.getClassLoader());
            Bundle extras = intent.getExtras();
            if (extras == null) {
                return null;
            }
            AbstractC0647H c0679p = (extras.getBoolean("EXTRA_DRAWER_FORWARD", false) || extras.getBoolean("EXTRA_DRIVE_FORWARD", false)) ? new C0679p(intent) : extras.getBoolean("EXTRA_WAREHOUSE_FORWARD", false) ? new C0653L(intent) : null;
            if (c0679p == null) {
                return null;
            }
            b.Companion companion = b.INSTANCE;
            if (companion.c(c0679p.getType()) == c.UNDEFINED) {
                String action = intent.getAction();
                c0679p.o((action != null && action.hashCode() == -58484670 && action.equals("android.intent.action.SEND_MULTIPLE")) ? b.MultiType : companion.b(intent.getType()));
            }
            return c0679p;
        }

        public final C0640D g(Intent intent) {
            return d(intent);
        }

        public final C0640D h(Intent intent) {
            return d(intent);
        }

        @JvmStatic
        public final AbstractC0671k i(Intent parcelIntent) throws ConnectValidationException {
            Intrinsics.j(parcelIntent, "parcelIntent");
            if (IntentUtils.a.g0(parcelIntent)) {
                throw new ConnectValidationException(2132019376);
            }
            AbstractC0671k c0692w = null;
            if (!Intrinsics.e("android.intent.action.SEND_MULTIPLE", parcelIntent.getAction()) && b.INSTANCE.b(parcelIntent.getType()) == b.None) {
                return null;
            }
            b.Companion companion = b.INSTANCE;
            b bVarB = companion.b(parcelIntent.getType());
            Bundle extras = parcelIntent.getExtras();
            if (extras == null) {
                return null;
            }
            switch (C0026a.a[bVarB.ordinal()]) {
                case 1:
                    if (C0678o.INSTANCE.a(parcelIntent)) {
                        c0692w = new C0638B(parcelIntent);
                    } else if (parcelIntent.hasExtra("android.intent.extra.shortcut.ID")) {
                        c0692w = new C0639C(parcelIntent);
                    } else if (!parcelIntent.hasExtra("android.intent.extra.STREAM")) {
                        c0692w = new C0637A(parcelIntent);
                    } else if (!parcelIntent.hasExtra("android.intent.extra.TEXT")) {
                        c0692w = new C0692w(parcelIntent);
                    } else {
                        c0692w = new C0694y(parcelIntent);
                    }
                    break;
                case 2:
                    c0692w = new C0693x(parcelIntent);
                    break;
                case 3:
                    c0692w = new C0691v(parcelIntent);
                    break;
                case 4:
                    c0692w = !parcelIntent.hasExtra("EXTRA_CHAT_FORWARD_EXTRA_KEY") ? (Intrinsics.e(parcelIntent.getType(), "text/html") && !C0692w.INSTANCE.a(parcelIntent)) ? new C0637A(parcelIntent) : new C0692w(parcelIntent) : new C0694y(parcelIntent);
                    break;
                case 5:
                    if (extras.getInt("EXTRA_CHAT_MESSAGE_TYPE_VALUE") != c.Audio.getValue()) {
                        c0692w = new C0692w(parcelIntent);
                        c0692w.o(b.File);
                    } else {
                        c0692w = new C0694y(parcelIntent);
                    }
                    break;
                case 6:
                    c0692w = new C0694y(parcelIntent);
                    c0692w.o(AbstractC0671k.INSTANCE.a(parcelIntent) ? b.MultiPhoto : b.Image);
                    break;
                case 7:
                    c0692w = new C0694y(parcelIntent);
                    c0692w.o(b.Video);
                    break;
                default:
                    if (parcelIntent.hasExtra("android.intent.extra.STREAM")) {
                        c0692w = new C0694y(parcelIntent);
                    }
                    break;
            }
            if (c0692w != null && companion.c(c0692w.getType()) == c.UNDEFINED) {
                if (Intrinsics.e(parcelIntent.getAction(), "android.intent.action.SEND_MULTIPLE")) {
                    c0692w.o(b.MultiType);
                    return c0692w;
                }
                c0692w.o(companion.b(parcelIntent.getType()));
            }
            return c0692w;
        }

        public final AbstractC0671k j(Intent intent) throws KakaoLinkSpec.KakaoLinkParseException, ConnectValidationException {
            Intrinsics.j(intent, "intent");
            a drawerConnection = t.a().i().getDrawerConnection();
            if (drawerConnection.b(intent)) {
                return drawerConnection.a(intent);
            }
            if (C0685q.INSTANCE.a(intent)) {
                return new C0685q(intent);
            }
            if (C0672l.INSTANCE.a(intent)) {
                return new C0672l(intent);
            }
            if (C0678o.INSTANCE.a(intent)) {
                return new C0678o(intent);
            }
            Intent intentA = C0658M.a(intent);
            if (intentA != null) {
                return AbstractC0671k.INSTANCE.b(intentA);
            }
            List<Intent> listB = C0658M.b(intent);
            if (listB.isEmpty()) {
                listB = null;
            }
            if (listB != null) {
                return AbstractC0671k.INSTANCE.c(intent, listB);
            }
            if (CollectionsKt.contains(CollectionsKt.listOf(new String[]{"android.intent.action.VIEW", "com.kakao.talk.intent.action.ENTER_CHAT_ROOM"}), intent.getAction())) {
                return e(intent);
            }
            if (CollectionsKt.contains(CollectionsKt.listOf(new String[]{"android.intent.action.SEND", "android.intent.action.SENDTO", "android.intent.action.SEND_MULTIPLE"}), intent.getAction())) {
                return d(intent);
            }
            if (Intrinsics.e(intent.getScheme(), "kakaolink")) {
                return h(intent);
            }
            if (Intrinsics.e(intent.getScheme(), "kakaoauth")) {
                return g(intent);
            }
            return null;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Fp.k$b */
    /* JADX INFO: compiled from: Connection.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"LFp/k$b;", "", "<init>", "(Ljava/lang/String;I)V", "", "getValue", "()Ljava/lang/String;", "value", "Companion", "a", "None", "Audio", "Image", "Video", "Text", "Contact", "Link", "GoChatRoom", "Friend", "Authentication", "VersionCheck", "Location", "PlusViral", "Profile", "KakaoSearch", "File", "MultiPhoto", "MultiType", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final b None = new b("None", 0);
        public static final b Audio = new b("Audio", 1);
        public static final b Image = new b("Image", 2);
        public static final b Video = new b("Video", 3);
        public static final b Text = new b("Text", 4);
        public static final b Contact = new b("Contact", 5);
        public static final b Link = new b("Link", 6);

        @Deprecated
        public static final b GoChatRoom = new b("GoChatRoom", 7);
        public static final b Friend = new b("Friend", 8);
        public static final b Authentication = new b("Authentication", 9);
        public static final b VersionCheck = new b("VersionCheck", 10);
        public static final b Location = new b("Location", 11);
        public static final b PlusViral = new b("PlusViral", 12);
        public static final b Profile = new b("Profile", 13);
        public static final b KakaoSearch = new b("KakaoSearch", 14);
        public static final b File = new b("File", 15);
        public static final b MultiPhoto = new b("MultiPhoto", 16);
        public static final b MultiType = new b("MultiType", 17);

        /* JADX INFO: renamed from: Fp.k$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: Connection.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LFp/k$b$a;", "", "<init>", "()V", "", "mimeType", "LFp/k$b;", "b", "(Ljava/lang/String;)LFp/k$b;", "a", "type", "LOp/c;", "c", "(LFp/k$b;)LOp/c;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {

            /* JADX INFO: renamed from: Fp.k$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Connection.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0027a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.Text.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.Audio.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.Video.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.Image.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[b.Contact.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[b.Location.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr[b.Link.ordinal()] = 7;
                    } catch (NoSuchFieldError unused7) {
                    }
                    try {
                        iArr[b.PlusViral.ordinal()] = 8;
                    } catch (NoSuchFieldError unused8) {
                    }
                    try {
                        iArr[b.Profile.ordinal()] = 9;
                    } catch (NoSuchFieldError unused9) {
                    }
                    try {
                        iArr[b.KakaoSearch.ordinal()] = 10;
                    } catch (NoSuchFieldError unused10) {
                    }
                    try {
                        iArr[b.File.ordinal()] = 11;
                    } catch (NoSuchFieldError unused11) {
                    }
                    try {
                        iArr[b.MultiPhoto.ordinal()] = 12;
                    } catch (NoSuchFieldError unused12) {
                    }
                    a = iArr;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b a(String mimeType) {
                return (mimeType == null || StringsKt__StringsKt.z0(mimeType)) ? b.None : new Regex("text/location").j(mimeType) ? b.Location : new Regex("text/x-vcard").j(mimeType) ? b.Contact : new Regex("text/html").j(mimeType) ? b.File : new Regex("text/.*").j(mimeType) ? b.File : new Regex("image/.*").j(mimeType) ? b.Image : new Regex("video/.*").j(mimeType) ? b.Video : new Regex("audio/.*").j(mimeType) ? b.Audio : new Regex("text/profile").j(mimeType) ? b.Profile : new Regex("text/search").j(mimeType) ? b.KakaoSearch : s.Y(mimeType, EnumC3281b.MIMETYPE_APPLICATION, false, 2, (Object) null) ? b.File : b.None;
            }

            public final b b(String mimeType) {
                return (mimeType == null || StringsKt__StringsKt.z0(mimeType)) ? b.None : new Regex("text/location").j(mimeType) ? b.Location : new Regex("text/x-vcard").j(mimeType) ? b.Contact : new Regex("text/html").j(mimeType) ? b.File : new Regex("text/calendar").j(mimeType) ? b.File : new Regex("text/x-vcalendar").j(mimeType) ? b.File : new Regex("text/comma-separated-values").j(mimeType) ? b.File : new Regex("text/tab-separated-values").j(mimeType) ? b.File : new Regex("text/.*").j(mimeType) ? b.Text : new Regex("image/.*").j(mimeType) ? b.Image : new Regex("video/.*").j(mimeType) ? b.Video : new Regex("audio/.*").j(mimeType) ? b.Audio : new Regex("text/profile").j(mimeType) ? b.Profile : new Regex("text/search").j(mimeType) ? b.KakaoSearch : s.Y(mimeType, EnumC3281b.MIMETYPE_APPLICATION, false, 2, (Object) null) ? b.File : b.None;
            }

            @JvmStatic
            public final c c(b type) {
                switch (type == null ? -1 : C0027a.a[type.ordinal()]) {
                    case 1:
                        return c.Text;
                    case 2:
                        return c.Audio;
                    case 3:
                        return c.Video;
                    case 4:
                        return c.Photo;
                    case 5:
                        return c.Contact;
                    case 6:
                        return c.Location;
                    case 7:
                        return c.KakaoLink;
                    case 8:
                        return c.PlusViral;
                    case 9:
                        return c.Profile;
                    case 10:
                        return c.SharpSearch;
                    case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                        return c.File;
                    case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                        return c.MultiPhoto;
                    default:
                        return c.UNDEFINED;
                }
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ b[] $values() {
            return new b[]{None, Audio, Image, Video, Text, Contact, Link, GoChatRoom, Friend, Authentication, VersionCheck, Location, PlusViral, Profile, KakaoSearch, File, MultiPhoto, MultiType};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
            INSTANCE = new Companion(null);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        @JvmStatic
        public static final c toChatMessageType(b bVar) {
            return INSTANCE.c(bVar);
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final String getValue() {
            return toString();
        }
    }

    public AbstractC0671k(Intent intent) {
        Intrinsics.j(intent, "intent");
        this.intent = intent;
    }

    @JvmStatic
    public static final AbstractC0647H l(Intent intent) {
        return INSTANCE.f(intent);
    }

    @JvmStatic
    public static final AbstractC0671k m(Intent intent) throws ConnectValidationException {
        return INSTANCE.i(intent);
    }

    public final b g(b type, Uri uri) {
        return (type != b.Image || new File(l.t(uri)).length() < 20971520) ? type : b.File;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Intent getIntent() {
        return this.intent;
    }

    public Intent i(Context context) {
        Intrinsics.j(context, "context");
        return MainActivity.W.e(context, IntentUtils.a.a.f(this.intent, "e"), "e");
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final b getType() {
        return this.type;
    }

    public final Uri k() {
        return this.intent.getData();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void n(android.util.SparseArray<Op.c> r7, java.util.List<? extends android.net.Uri> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "chatLogTypeList"
            kotlin.jvm.internal.Intrinsics.j(r7, r0)
            Fp.k$b r0 = r6.type
            Fp.k$b r1 = ry0.AbstractC0671k.b.MultiType
            r2 = 0
            if (r0 != r1) goto L60
            if (r8 == 0) goto L92
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r8, r1)
            r0.<init>(r1)
            java.util.Iterator r8 = r8.iterator()
        L1f:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L92
            java.lang.Object r1 = r8.next()
            int r3 = r2 + 1
            if (r2 >= 0) goto L30
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L30:
            android.net.Uri r1 = (android.net.Uri) r1
            java.lang.Object r4 = r7.get(r2)
            if (r4 != 0) goto L59
            com.kakao.talk.application.App$a r4 = com.kakao.talk.application.App.I
            com.kakao.talk.application.App r4 = r4.a()
            java.lang.String r4 = com.kakao.talk.util.l.b.p(r4, r1)
            if (r4 == 0) goto L54
            Fp.k$b$a r5 = ry0.AbstractC0671k.b.INSTANCE
            Fp.k$b r4 = r5.a(r4)
            Fp.k$b r1 = r6.g(r4, r1)
            Op.c r1 = r5.c(r1)
            if (r1 != 0) goto L56
        L54:
            Op.c r1 = Op.c.File
        L56:
            r7.put(r2, r1)
        L59:
            kotlin.Unit r1 = kotlin.Unit.a
            r0.add(r1)
            r2 = r3
            goto L1f
        L60:
            if (r8 == 0) goto L92
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L68:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r0 = r8.next()
            int r1 = r2 + 1
            if (r2 >= 0) goto L79
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L79:
            android.net.Uri r0 = (android.net.Uri) r0
            java.lang.Object r3 = r7.get(r2)
            if (r3 != 0) goto L90
            Fp.k$b$a r3 = ry0.AbstractC0671k.b.INSTANCE
            Fp.k$b r4 = r6.type
            Fp.k$b r0 = r6.g(r4, r0)
            Op.c r0 = r3.c(r0)
            r7.put(r2, r0)
        L90:
            r2 = r1
            goto L68
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.AbstractC0671k.n(android.util.SparseArray, java.util.List):void");
    }

    public final void o(b bVar) {
        this.type = bVar;
    }
}
