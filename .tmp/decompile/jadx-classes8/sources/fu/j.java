package fu;

import L00.r0;
import Sz0.t;
import Yt.ExpiringMediaFileItem;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import com.kakao.talk.application.App;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.db.model.chatlog.C1900b;
import java.io.File;
import java.time.LocalDateTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.EnumC1925a;

/* JADX INFO: compiled from: ExpiringMediaUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lfu/j;", "", "<init>", "()V", "Ljava/time/LocalDateTime;", "time", "", "startOffsetDays", "durationDays", "", "e", "(Ljava/time/LocalDateTime;II)Ljava/lang/String;", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "g", "(Lcom/kakao/talk/db/model/chatlog/c;)Z", "LYt/e;", "item", "h", "(LYt/e;)Z", "Landroid/content/Context;", "context", "", "size", "Lkotlin/Function0;", "", "doProgress", "i", "(Landroid/content/Context;JLkotlin/jvm/functions/Function0;)V", "Lug/e;", "b", "Lkotlin/Lazy;", "f", "()Lug/e;", "audioController", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class j {
    public static final j a = new j();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy audioController = LazyKt__LazyJVMKt.b(new Function0() { // from class: fu.g
        public final Object invoke() {
            return j.d();
        }
    });
    public static final int c = 8;

    public static final ug.e d() {
        return new ug.e();
    }

    public static final Unit j(Function0 function0, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        EnumC1925a.C072.action(10).h();
        function0.invoke();
        return Unit.a;
    }

    public static final Unit k(Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        EnumC1925a.C072.action(9).h();
        return Unit.a;
    }

    public final String e(LocalDateTime time, int startOffsetDays, int durationDays) {
        Intrinsics.j(time, "time");
        App appA = App.I.a();
        LocalDateTime localDateTimePlusDays = time.plusDays(startOffsetDays);
        LocalDateTime localDateTimePlusDays2 = time.plusDays((startOffsetDays + durationDays) - 1);
        if (startOffsetDays == 0 && durationDays == 1) {
            String string = appA.getString(2132019478, Integer.valueOf(localDateTimePlusDays2.getMonthValue()), Integer.valueOf(localDateTimePlusDays2.getDayOfMonth()));
            Intrinsics.i(string, "getString(...)");
            return string;
        }
        if (startOffsetDays == 0 && durationDays != 1) {
            String string2 = appA.getString(2132019479, Integer.valueOf(localDateTimePlusDays.getMonthValue()), Integer.valueOf(localDateTimePlusDays.getDayOfMonth()), Integer.valueOf(localDateTimePlusDays2.getMonthValue()), Integer.valueOf(localDateTimePlusDays2.getDayOfMonth()));
            Intrinsics.i(string2, "getString(...)");
            return string2;
        }
        if (startOffsetDays == 1 && durationDays == 1) {
            String string3 = appA.getString(2132019485, Integer.valueOf(localDateTimePlusDays2.getMonthValue()), Integer.valueOf(localDateTimePlusDays2.getDayOfMonth()));
            Intrinsics.i(string3, "getString(...)");
            return string3;
        }
        if (startOffsetDays == 1 && durationDays != 1) {
            String string4 = appA.getString(2132019480, Integer.valueOf(localDateTimePlusDays.getMonthValue()), Integer.valueOf(localDateTimePlusDays.getDayOfMonth()), Integer.valueOf(localDateTimePlusDays2.getMonthValue()), Integer.valueOf(localDateTimePlusDays2.getDayOfMonth()));
            Intrinsics.i(string4, "getString(...)");
            return string4;
        }
        if (startOffsetDays == 2 && durationDays == 1) {
            String string5 = appA.getString(2132019481, Integer.valueOf(localDateTimePlusDays2.getMonthValue()), Integer.valueOf(localDateTimePlusDays2.getDayOfMonth()));
            Intrinsics.i(string5, "getString(...)");
            return string5;
        }
        if (startOffsetDays == 2 && durationDays != 1) {
            String string6 = appA.getString(2132019482, Integer.valueOf(localDateTimePlusDays.getMonthValue()), Integer.valueOf(localDateTimePlusDays.getDayOfMonth()), Integer.valueOf(localDateTimePlusDays2.getMonthValue()), Integer.valueOf(localDateTimePlusDays2.getDayOfMonth()));
            Intrinsics.i(string6, "getString(...)");
            return string6;
        }
        if (startOffsetDays > 2 && durationDays == 1) {
            String string7 = appA.getString(2132019483, Integer.valueOf(localDateTimePlusDays2.getMonthValue()), Integer.valueOf(localDateTimePlusDays2.getDayOfMonth()));
            Intrinsics.i(string7, "getString(...)");
            return string7;
        }
        if (startOffsetDays <= 2 || durationDays == 1) {
            return "";
        }
        String string8 = appA.getString(2132019484, Integer.valueOf(localDateTimePlusDays.getMonthValue()), Integer.valueOf(localDateTimePlusDays.getDayOfMonth()), Integer.valueOf(localDateTimePlusDays2.getMonthValue()), Integer.valueOf(localDateTimePlusDays2.getDayOfMonth()));
        Intrinsics.i(string8, "getString(...)");
        return string8;
    }

    public final ug.e f() {
        return (ug.e) audioController.getValue();
    }

    public final boolean g(com.kakao.talk.db.model.chatlog.c chatLog) {
        return chatLog == null || chatLog.L1() || com.kakao.talk.db.model.chatlog.c.INSTANCE.d(chatLog);
    }

    public final boolean h(ExpiringMediaFileItem item) {
        String path;
        Intrinsics.j(item, "item");
        com.kakao.talk.db.model.chatlog.c cVarH = item.getChatLog();
        if (cVarH == null) {
            return false;
        }
        if (cVarH instanceof C1900b) {
            C1900b c1900b = (C1900b) cVarH;
            return f().o(c1900b.h(), c1900b.q(), c1900b.getId(), c1900b.getChatRoomId(), (Long) null, c1900b.getCreatedAt(), (Handler) null).m();
        }
        if (cVarH instanceof com.kakao.talk.db.model.chatlog.g) {
            String strZ = r0.a.z(((com.kakao.talk.db.model.chatlog.g) cVarH).j());
            if (t.u(strZ) && (path = Uri.parse(strZ).getPath()) != null && !StringsKt__StringsKt.z0(path)) {
                File file = new File(path);
                if (file.exists() && file.length() == item.getSize()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void i(Context context, long size, final Function0<Unit> doProgress) {
        Intrinsics.j(context, "context");
        Intrinsics.j(doProgress, "doProgress");
        if (size <= 20971520) {
            doProgress.invoke();
        } else {
            EnumC1925a.C072.action(8).h();
            b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, context, null, 2, null).e0(2132019477).E(2132019476).w(false).S(2132017167, new Function2() { // from class: fu.h
                public final Object invoke(Object obj, Object obj2) {
                    return j.j(doProgress, (Dialog) obj, obj2);
                }
            }).G(2132017156, new Function2() { // from class: fu.i
                public final Object invoke(Object obj, Object obj2) {
                    return j.k((Dialog) obj, obj2);
                }
            }).k0();
        }
    }
}
