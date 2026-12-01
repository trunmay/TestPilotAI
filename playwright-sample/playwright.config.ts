import { defineConfig, devices } from '@playwright/test';

export default defineConfig({

    testDir: './tests',

    fullyParallel: false,

    forbidOnly: true,

    retries: 1,

    workers: 1,

    timeout: 10000,

    reporter: [
        ['list'],
        ['json', { outputFile: 'reports/results.json' }]
    ],

    use: {
        headless: true,
        screenshot: 'only-on-failure',
        trace: 'retain-on-failure'
    },

    projects: [
        {
            name: 'chromium',
            use: { ...devices['Desktop Chrome'] }
        }
    ]

});