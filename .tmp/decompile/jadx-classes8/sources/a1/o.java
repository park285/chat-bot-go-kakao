package a1;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TalkTheme.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Llr/o;", "Landroid/content/ContextWrapper;", "Landroid/content/Context;", "context", "", "isDarkTheme", "<init>", "(Landroid/content/Context;Z)V", "a", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: lr.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TalkTheme.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Llr/o$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isDarkTheme", "b", "(Landroid/content/Context;Z)Landroid/content/Context;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Context b(Context context, boolean isDarkTheme) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            m.x(configuration, isDarkTheme);
            Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
            return contextCreateConfigurationContext == null ? context : contextCreateConfigurationContext;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, boolean z) {
        super(INSTANCE.b(context, z));
        Intrinsics.j(context, "context");
    }
}
