import { executeOperations, loadDefaultOperations } from '../../../shared/api/client.js'

const ENDPOINT = '/api/treemap/execute'
const DEFAULT_OPERATIONS_ENDPOINT = '/api/treemap/getAllOperations'


/**
 * @param {{name: string, arguments: (number|string)[]}[]} operations
 * @returns {Promise<{steps: object[], totalSteps: number}>}
 */
export function executeTreeMapOperations(operations) {
  return executeOperations(ENDPOINT, operations)
}

export function fetchDefaultOperations() {
  return loadDefaultOperations(DEFAULT_OPERATIONS_ENDPOINT)
}
