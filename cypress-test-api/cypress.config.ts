import { defineConfig } from "cypress";
import fs from "fs";
import path from "path";

export default defineConfig({
  reporter: 'mochawesome',
  reporterOptions: {
    reportDir: 'cypress/reports',
    overwrite: false,
    html: true,
    json: true
  },
  e2e: {
    setupNodeEvents(on) {
      on("task", {
        saveResponse({ filename, data }) {
          const dir = "cypress/responses";
          if (!fs.existsSync(dir)) fs.mkdirSync(dir);

          fs.writeFileSync(
            path.join(dir, filename),
            JSON.stringify(data, null, 2)
          );
          return null;
        }
      });
    }
  }
});
