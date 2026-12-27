package Y1;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class S extends View {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Movie f3466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f3467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f3468j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(Context context, Movie movie) {
        super(context);
        F1.j.e(context, "context");
        this.f3466h = movie;
        this.f3467i = new Paint(3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        F1.j.e(canvas, "canvas");
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f3468j == 0) {
            this.f3468j = jUptimeMillis;
        }
        Movie movie = this.f3466h;
        movie.setTime((int) ((jUptimeMillis - this.f3468j) % ((long) (movie.duration() > 0 ? movie.duration() : 1000))));
        float fMin = Math.min(getWidth() / movie.width(), getHeight() / movie.height());
        canvas.save();
        canvas.translate((getWidth() - (movie.width() * fMin)) / 2.0f, (getHeight() - (movie.height() * fMin)) / 2.0f);
        canvas.scale(fMin, fMin);
        movie.draw(canvas, 0.0f, 0.0f, this.f3467i);
        canvas.restore();
        invalidate();
    }
}
