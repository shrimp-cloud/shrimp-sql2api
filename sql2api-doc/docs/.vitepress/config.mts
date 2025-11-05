import { withMermaid } from 'vitepress-plugin-mermaid';

// https://vitepress.dev/reference/site-config
export default withMermaid({
  title: "Sql2Api",
  description: "A sql to an api",
  head: [
    ['link', { rel: 'icon', href: '/favicon.svg' }],
    [
      'script',
      {},
      `
      var _hmt = _hmt || [];
      (function() {
        var hm = document.createElement("script");
        hm.src = "https://hm.baidu.com/hm.js?61bc27cf792a14c9699bdf7e5fbf7f82";
        var s = document.getElementsByTagName("script")[0];
        s.parentNode.insertBefore(hm, s);
      })();
      `,
    ],
  ],
  themeConfig: {
    // https://vitepress.dev/reference/default-theme-config
    logo: '/favicon.svg',
    search: {
      provider: 'local'
    },
    lastUpdated: {
      text: '最近更新',
    },
    docFooter: {
      prev: '前一篇',
      next: '后一篇'
    },
    nav: [
      { text: 'Home', link: '/' },
      { text: '指南', link: '/guide/' },

      {
        text: '生态',
        items: [
          { text: '框架: Shrimp-Cloud', link: 'https://github.com/shrimp-cloud/shrimp-cloud' },
        ]
      },
    ],

    sidebar: [
      {
        text: '指南',
        items: [
          { text: '简介', link: '/guide/' },
          { text: '快速开始', link: '/guide/start' },
          { text: '配置项', link: '/guide/config' },
          { text: '表清单', link: '/guide/tables' },
          { text: '后续计划', link: '/guide/plan' },
        ]
      }
    ],

    editLink: {text: 'Edit', pattern: 'https://github.com/shrimp-cloud/shrimp-sql2api/edit/main/docs/:path'},
    socialLinks: [
      { icon: 'github', link: 'https://github.com/shrimp-cloud/shrimp-sql2api' }
    ],
    footer: {
      message: 'Released under the MIT License.',
      copyright: 'Copyright © 2016-present Shrimp Workstudio <a href="https://beian.miit.gov.cn/" target="_blank">粤ICP备16022017号-2</a>'
    },
  }
})
