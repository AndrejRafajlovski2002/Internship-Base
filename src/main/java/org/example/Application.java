package org.example;

import org.example.Components.QuoteComponent;
import org.example.Components.RemotePostPreviewComponent;
import org.example.Components.SectionOverviewComponent;
import org.example.Model.Component;
import org.example.Model.Page;
import org.example.Pages.ArticlePage;
import org.example.Service.PageLookupService;
import org.example.Service.RemotePostPreviewService;
import org.example.Service.Impl.PageLookupServiceImpl;
import org.example.Service.Impl.RemotePostPreviewServiceImpl;
import org.example.Service.Impl.SectionOverviewServiceImpl;
import org.example.exception.RemotePostException;

import java.time.LocalDate;
import java.util.Optional;

/**
 * Console entry for exercising the page model, components, and integrations.
 */
public final class Application {

    private static final String PATH_HOME = "/site/home";
    private static final String PATH_BLOG = "/site/blog";
    private static final String PATH_SAMPLE_ARTICLE = "/site/blog/post-a";

    private final PageLookupService pageLookup;
    private final RemotePostPreviewService remotePostPreviewService;

    public Application() {
        this(new PageLookupServiceImpl(), new RemotePostPreviewServiceImpl());
    }

    Application(PageLookupService pageLookup, RemotePostPreviewService remotePostPreviewService) {
        this.pageLookup = pageLookup;
        this.remotePostPreviewService = remotePostPreviewService;
    }

    public void run() {
        Page siteRoot = buildSampleSite();

        printPageLookup(siteRoot);
        System.out.println();

        printQuote(siteRoot);
        System.out.println();

        printSectionOverview(siteRoot);
        System.out.println();

        printRemotePostPreview();
    }

    private Page buildSampleSite() {
        Page site = new Page("site");
        Page home = new Page("home");
        Page blog = new Page("blog");
        ArticlePage postA = new ArticlePage("post-a", "Jane Doe", LocalDate.of(2026, 1, 15));
        Page postB = new Page("post-b");
        Page postBReply = new Page("post-b-reply");
        Page postC = new Page("post-c");
        Page about = new Page("about");

        site.addChild(home);
        site.addChild(blog);
        site.addChild(about);
        blog.addChild(postA);
        blog.addChild(postB);
        blog.addChild(postC);
        postB.addChild(postBReply);

        home.addComponent(new QuoteComponent(
                "Marcus Aurelius",
                "You have power over your mind — not outside events.",
                "https://example.com/meditations"));

        blog.addComponent(new SectionOverviewComponent(
                "Blog section",
                blog,
                new SectionOverviewServiceImpl()));

        return site;
    }

    private void printPageLookup(Page siteRoot) {
        System.out.println("--- Page lookup ---");
        resolvePage(siteRoot, PATH_SAMPLE_ARTICLE).ifPresentOrElse(
                page -> {
                    System.out.println("Resolved " + PATH_SAMPLE_ARTICLE + " -> " + page.getName());
                    if (page instanceof ArticlePage article) {
                        System.out.println("  Author: " + article.getAuthor());
                        System.out.println("  Published: " + article.getPublishedDate());
                    }
                },
                () -> System.out.println("No page at " + PATH_SAMPLE_ARTICLE));
    }

    private void printQuote(Page siteRoot) {
        System.out.println("--- Quote component ---");
        Page home = resolvePage(siteRoot, PATH_HOME)
                .orElseThrow(() -> new IllegalStateException("Fixture missing: " + PATH_HOME));
        firstComponent(home, QuoteComponent.class).ifPresentOrElse(
                quote -> {
                    System.out.println("Attribution: " + quote.getAttribution());
                    System.out.println("Body: " + quote.getBody());
                    System.out.println("Source: " + quote.getSourceUrl());
                },
                () -> System.out.println("No quote on " + PATH_HOME));
    }

    private void printSectionOverview(Page siteRoot) {
        System.out.println("--- Section overview ---");
        Page blog = resolvePage(siteRoot, PATH_BLOG)
                .orElseThrow(() -> new IllegalStateException("Fixture missing: " + PATH_BLOG));
        SectionOverviewComponent overview = firstComponent(blog, SectionOverviewComponent.class)
                .orElseThrow(() -> new IllegalStateException("Fixture missing: SectionOverviewComponent on blog"));

        final int expectedSubtreePages = 5;
        int total = overview.getTotalPageCount();
        System.out.println("Overview title: " + overview.getTitle());
        System.out.println("Section root: " + overview.getSectionRoot().getPath());
        System.out.println("Pages in section (subtree): " + total);
        System.out.println("Expected (manual): blog + post-a + post-b + post-b-reply + post-c = " + expectedSubtreePages);
        if (total != expectedSubtreePages) {
            throw new AssertionError("Subtree page count mismatch: expected " + expectedSubtreePages + ", was " + total);
        }
        System.out.println("Subtree count verified.");
    }

    private void printRemotePostPreview() {
        System.out.println("--- Remote post preview ---");
        try {
            RemotePostPreviewComponent preview = new RemotePostPreviewComponent(remotePostPreviewService);
            System.out.println(preview.loadFormattedPreview());
        } catch (RemotePostException e) {
            System.err.println("Remote post preview failed: " + e.getMessage());
            throw e;
        }
    }

    private Optional<Page> resolvePage(Page root, String path) {
        return pageLookup.findByPath(root, path);
    }

    private static <T extends Component> Optional<T> firstComponent(Page page, Class<T> type) {
        return page.getComponents().stream()
                .filter(type::isInstance)
                .map(type::cast)
                .findFirst();
    }
}
